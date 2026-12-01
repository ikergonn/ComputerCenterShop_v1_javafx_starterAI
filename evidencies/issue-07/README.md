# RA2-ISSUE-07 · Consultes i resultats — evidència

Totes les captures són de l'execució real al nostre ordinador (Eclipse, ComputerCenterShop amb `mvn clean javafx:run` i la consola d'H2 sobre `data/computercenter_v1_starter`).

## 1. `getInventory()` — SELECT ordenat i recorregut amb `while`

![Codi getInventory](1_codi_getInventory.jpg)

- `SELECT id, name, wholesaler_price, available, stock FROM products ORDER BY id`.
- `Statement` i `ResultSet` dins d'un `try-with-resources`, així es tanquen sols.
- `while (resultSet.next())` recorre totes les files i cada fila passa per `mapProduct()`.
- Retorna un `ArrayList<Product>`: el `ResultSet` no surt del DAO.

## 2. `findProductByName()` — cerca amb `PreparedStatement`

![Codi findProductByName](2_codi_findProductByName.jpg)

- `WHERE name = ?` i el nom amb `setString(1, name)`, sense concatenar.
- `if (resultSet.next())` perquè el nom és `UNIQUE` i només pot haver-hi una fila.
- Si no hi ha cap fila retorna `null`.

## 3. `mapProduct()` — fila → objecte de domini

![Codi mapProduct](3_codi_mapProduct.jpg)

- Llegeix les columnes de la fila actual (`getString`, `getDouble`, `getBoolean`, `getInt`).
- Crea el `Product` amb un `Amount` per al preu i li assigna l'`id` de la base de dades amb `setId`.

## 4. La taula JavaFX mostra l'inventari

![Inventari carregat](4_app_inventari_carregat.jpg)

En connectar, la taula carrega els productes persistits (*SSD 1TB* i *RAM 32GB*): **Inventari carregat: 2 productes**.

## 5. Inserim un producte i la consulta el recull

![Inventari després d'inserir](5_app_inventari_despres_inserir.jpg)

Inserim *Teclat mecanic* (45.00, estoc 6). La taula es refresca amb `getInventory()` i apareix amb **id 4**.

## 6. Comprovació a la base de dades

![Consulta BD](6_consulta_bd.jpg)

La consola d'H2 mostra les mateixes 3 files que la taula JavaFX.

## Criteris d'acceptació

| Criteri | Evidència |
| --- | --- |
| La consulta retorna productes persistits | Captures 4, 5 i 6 |
| Cada fila es transforma en un objecte de domini | Captura 3 (`mapProduct`) i captura 4 (la taula mostra objectes `Product`) |
| El `ResultSet` no surt de la capa DAO | Captures 1 i 2: els mètodes retornen `ArrayList<Product>` i `Product` |
