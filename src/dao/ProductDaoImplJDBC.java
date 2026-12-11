package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.sql.CallableStatement;import java.util.ArrayList;

import model.Amount;
import model.Product;

public class ProductDaoImplJDBC implements ProductDao {
	private static final String DEFAULT_DB_URL = "jdbc:h2:./data/computercenter_v1_starter;AUTO_SERVER=FALSE";
	private static final String DEFAULT_USER = "sa";
	private static final String DEFAULT_PASSWORD = "";

	private Connection conn;

	@Override
	public void connect() throws SQLException {
		String url = System.getProperty("computercenter.db.url", DEFAULT_DB_URL);
		String user = System.getProperty("computercenter.db.user", DEFAULT_USER);
		String password = System.getProperty("computercenter.db.password", DEFAULT_PASSWORD);

		//  RA2-ISSUE-02: obrir la connexio amb DriverManager i guardar-la a conn.
		// Pista: usa url, user i password, i comprova com es declara el connector al pom.xml.
		conn = DriverManager.getConnection(url, user, password);	
		}

	@Override
	public void disconnect() throws SQLException {
		// RA2-ISSUE-08: tancar la connexio una sola vegada i deixar-la a null.
		try {
			if (conn != null && !conn.isClosed()) {
				conn.close();
			}
		} finally {
			conn = null;
		}
	}

	@Override
	public void initSchema() throws SQLException {
		// RA2-ISSUE-03: DDL de l'esquema relacional + alias + seed inicial.
		try (Statement statement = requireConnection().createStatement()) {
			statement.execute("CREATE TABLE IF NOT EXISTS products ("
					+ "id IDENTITY PRIMARY KEY, "
					+ "name VARCHAR(80) NOT NULL UNIQUE, "
					+ "wholesaler_price DECIMAL(10,2) NOT NULL, "
					+ "available BOOLEAN NOT NULL, "
					+ "stock INT NOT NULL)");

			statement.execute("CREATE TABLE IF NOT EXISTS inventory_history ("
					+ "id IDENTITY PRIMARY KEY, "
					+ "product_id BIGINT NOT NULL, "
					+ "action VARCHAR(40) NOT NULL, "
					+ "quantity INT NOT NULL, "
					+ "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
					+ "FOREIGN KEY (product_id) REFERENCES products(id))");

			statement.execute("CREATE ALIAS IF NOT EXISTS STOCK_ALERT_LIMIT FOR \""
					+ ProductDaoImplJDBC.class.getName() + ".stockAlertLimit\"");

			int totalProducts = 0;
			try (ResultSet resultSet = statement.executeQuery("SELECT COUNT(*) FROM products")) {
				if (resultSet.next()) {
					totalProducts = resultSet.getInt(1);
				}
			}

			if (totalProducts == 0) {
				statement.executeUpdate("INSERT INTO products(name, wholesaler_price, available, stock) VALUES "
						+ "('SSD 1TB', 60.00, TRUE, 8), "
						+ "('RAM 32GB', 90.50, TRUE, 3), "
						+ "('Teclat mecanic', 45.00, TRUE, 6)");
				System.out.println("[initSchema] Esquema creat i seed inicial inserit (3 productes).");
			} else {
				System.out.println("[initSchema] Esquema ja existent (" + totalProducts + " productes), no es duplica el seed.");
			}
		}
	}

	@Override
	public ArrayList<Product> getInventory() throws SQLException {
		// RA2-ISSUE-07: SELECT ordenat i cada fila convertida en Product amb mapProduct().
		String sql = "SELECT id, name, wholesaler_price, available, stock FROM products ORDER BY id";
		ArrayList<Product> inventory = new ArrayList<>();
		try (Statement statement = requireConnection().createStatement();
				ResultSet resultSet = statement.executeQuery(sql)) {
			while (resultSet.next()) {
				inventory.add(mapProduct(resultSet));
			}
		}
		return inventory;
	}

	@Override
	public Product findProductByName(String name) throws SQLException {
		// RA2-ISSUE-07: cerca per nom amb PreparedStatement; null si no hi ha cap fila.
		String sql = "SELECT id, name, wholesaler_price, available, stock FROM products WHERE name = ?";
		try (PreparedStatement preparedStatement = requireConnection().prepareStatement(sql)) {
			preparedStatement.setString(1, name);
			try (ResultSet resultSet = preparedStatement.executeQuery()) {
				if (resultSet.next()) {
					return mapProduct(resultSet);
				}
				return null;
			}
		}
	}

	@Override
	public int insertProduct(Product product) throws SQLException {
		// RA2-ISSUE-04: insercio parametritzada amb PreparedStatement.
		String sql = "INSERT INTO products(name, wholesaler_price, available, stock) VALUES (?, ?, ?, ?)";
		try (PreparedStatement preparedStatement = requireConnection().prepareStatement(sql)) {
			preparedStatement.setString(1, product.getName());
			preparedStatement.setDouble(2, product.getWholesalerPrice().getValue());
			preparedStatement.setBoolean(3, product.isAvailable());
			preparedStatement.setInt(4, product.getStock());
			return preparedStatement.executeUpdate();
		}
	}

	@Override
	public int updateStock(String name, int newStock) throws SQLException {
		// RA2-ISSUE-05: actualitzar stock i available (true si l'estoc es major que zero).
		String sql = "UPDATE products SET stock = ?, available = ? WHERE name = ?";
		try (PreparedStatement preparedStatement = requireConnection().prepareStatement(sql)) {
			preparedStatement.setInt(1, newStock);
			preparedStatement.setBoolean(2, newStock > 0);
			preparedStatement.setString(3, name);
			return preparedStatement.executeUpdate();
		}
	}

	@Override
	public int deleteProduct(String name) throws SQLException {
		// RA2-ISSUE-06: eliminar per nom amb PreparedStatement i retornar files afectades.
		String sql = "DELETE FROM products WHERE name = ?";
		try (PreparedStatement preparedStatement = requireConnection().prepareStatement(sql)) {
			preparedStatement.setString(1, name);
			return preparedStatement.executeUpdate();
		} catch (SQLIntegrityConstraintViolationException e) {
			// La FK de inventory_history impedeix esborrar un producte amb historial associat.
			throw new SQLException("No es pot eliminar '" + name + "': te moviments a inventory_history "
					+ "(clau forana product_id). Cal conservar el producte o esborrar abans el seu historial.",
					e.getSQLState(), e.getErrorCode(), e);
		}
	}

	@Override
	public void registerStockChange(String name, int unitsToAdd) throws SQLException {
		// RA2-ISSUE-09: operacio composta (estoc + historial) dins d'una transaccio.
		Connection connection = requireConnection();
		boolean previousAutoCommit = connection.getAutoCommit();
		try {
			connection.setAutoCommit(false);

			// 1. Buscar el producte
			long productId;
			int currentStock;
			try (PreparedStatement find = connection.prepareStatement("SELECT id, stock FROM products WHERE name = ?")) {
				find.setString(1, name);
				try (ResultSet resultSet = find.executeQuery()) {
					if (!resultSet.next()) {
						throw new SQLException("Producte no trobat: " + name);
					}
					productId = resultSet.getLong("id");
					currentStock = resultSet.getInt("stock");
				}
			}

			// 2. Actualitzar l'estoc i la disponibilitat
			int newStock = currentStock + unitsToAdd;
			try (PreparedStatement update = connection.prepareStatement(
					"UPDATE products SET stock = ?, available = ? WHERE id = ?")) {
				update.setInt(1, newStock);
				update.setBoolean(2, newStock > 0);
				update.setLong(3, productId);
				update.executeUpdate();
			}

			// Regla de negoci: l'estoc no pot quedar negatiu. L'UPDATE ja s'ha fet, el rollback el desfa.
			if (newStock < 0) {
				throw new SQLException("L'estoc de '" + name + "' quedaria negatiu (" + newStock
						+ "). S'ha desfet la transaccio.");
			}

			// 3. Inserir el registre a inventory_history
			try (PreparedStatement history = connection.prepareStatement(
					"INSERT INTO inventory_history(product_id, action, quantity) VALUES (?, ?, ?)")) {
				history.setLong(1, productId);
				history.setString(2, unitsToAdd > 0 ? "ENTRADA" : "SORTIDA");
				history.setInt(3, unitsToAdd);
				history.executeUpdate();
			}

			// 4. Tot ha anat be
			connection.commit();
		} catch (SQLException e) {
			// 5. Error: desfer tot el que s'havia fet a la transaccio
			try {
				connection.rollback();
			} catch (SQLException rollbackError) {
				e.addSuppressed(rollbackError);
			}
			throw e;
		} finally {
			// 6. Deixar autoCommit com estava
			connection.setAutoCommit(previousAutoCommit);
		}
	}

	@Override
	public boolean evaluateStockAlertWithProcedure(int stock) throws SQLException {
	    // RA2-ISSUE-10: cridar STOCK_ALERT_LIMIT amb CallableStatement i parametre d'entrada.
	    String sql = "{ ? = call STOCK_ALERT_LIMIT(?) }";

	    try (CallableStatement cs = requireConnection().prepareCall(sql)) {
	        cs.registerOutParameter(1, java.sql.Types.INTEGER);
	        cs.setInt(2, stock);
	        cs.execute();

	        return cs.getInt(1) == 1;
	    }
	}
	public static int stockAlertLimit(int stock) {
	    return stock < 5 ? 1 : 0;
	}
	private Product mapProduct(ResultSet resultSet) throws SQLException {
		// RA2-ISSUE-07: fila actual del ResultSet -> objecte de domini Product.
		Product product = new Product(
				resultSet.getString("name"),
				new Amount(resultSet.getDouble("wholesaler_price")),
				resultSet.getBoolean("available"),
				resultSet.getInt("stock"));
		product.setId(resultSet.getInt("id"));
		return product;
	}

	private SQLFeatureNotSupportedException pending(String message) {
		return new SQLFeatureNotSupportedException(message);
	}

	private Connection requireConnection() throws SQLException {
		if (conn == null || conn.isClosed()) {
			throw new SQLException("Connexio no disponible. Revisa RA2-ISSUE-02.");
		}
		return conn;
	}
}