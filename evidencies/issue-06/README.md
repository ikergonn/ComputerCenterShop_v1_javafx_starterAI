# RA2-ISSUE-06 · Eliminació controlada — evidència

Totes les captures són de l'execució real al nostre ordinador (Eclipse, ComputerCenterShop amb `mvn clean javafx:run` i la consola d'H2 sobre `data/computercenter_v1_starter`).

Preparació: per provar el cas de restricció hem afegit un moviment a `inventory_history` per al producte *SSD 1TB* (`ENTRADA`, 2 unitats), perquè `registerStockChange` (ISSUE-09) encara no està fet.

## 1. Codi de `deleteProduct`

![Codi deleteProduct](1_codi_deleteProduct.jpg)

- `DELETE FROM products WHERE name = ?` amb `PreparedStatement`; el nom va amb `setString(1, name)`, sense concatenar.
- `executeUpdate()` retorna les files eliminades.
- Si el producte té historial, la clau forana de `inventory_history` impedeix l'esborrat i H2 llança `SQLIntegrityConstraintViolationException`. La capturem i llancem un `SQLException` amb un missatge que explica el motiu.
- No fem esborrat en cascada ni esborrat lògic (fora d'abast).

## 2. Consulta abans

![Consulta abans](2_consulta_abans.jpg)

Hi ha 3 productes i *SSD 1TB* té 1 moviment a l'historial.

## 3. Eliminar "Teclat mecanic" des de la UI

![Eliminar Teclat mecanic](3_app_eliminar_teclat.jpg)

Escrivim el nom a *Nom* i premem *Eliminar*: **Files eliminades: 1**.

## 4. Intentar eliminar "SSD 1TB" (té historial)

![Error historial](4_app_error_historial.jpg)

La restricció ho impedeix i l'error queda explicat a la pantalla.

## 5. Producte inexistent ("Monitor 4K")

![Producte inexistent](5_app_producte_inexistent.jpg)

**Files eliminades: 0**, sense error.

## 6. Consulta després

![Consulta després](6_consulta_despres.jpg)

*Teclat mecanic* ja no hi és; *SSD 1TB* continua amb el seu historial intacte.

## Criteris d'acceptació

| Criteri | Evidència |
| --- | --- |
| L'eliminació retorna un nombre de files afectades | Captures 3 (1) i 5 (0) |
| La consulta posterior confirma el resultat | Captura 6 |
| Si hi ha restricció, l'error queda explicat | Captura 4 |

Commit: [21a420f](https://github.com/ikergonn/ComputerCenterShop_v1_javafx_starterAI/commit/21a420f)
