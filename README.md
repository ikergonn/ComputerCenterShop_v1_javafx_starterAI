# ComputerCenterShop — pràctica integradora RA2

> **Plantilla de l'equip.** Copieu aquest fitxer al vostre repositori de treball i completeu-lo a mesura que avanceu. No inclou solucions de codi: les decisions, proves i explicacions han de ser vostres.

## Fitxa de l'equip

- Integrants: **[Iker Gonzalez]** i **[Andy Villacis]**
- Repositori compartit: **[URL del repositori]**
- Branca de treball habitual: **[nom de la branca]**
- Data d'inici: **[AAAA-MM-DD]**
- Última actualització: **[AAAA-MM-DD]**

## Propòsit del projecte

En aquesta pràctica desenvolupem una aplicació Java que accedeix a una base de dades relacional amb JDBC. Treballem sobre el projecte *starter* indicat pel professorat i fem servir el backlog RA2 per organitzar les tasques, els commits, les proves i les decisions tècniques.

El repositori ha de mostrar el procés de treball real de l'equip. No es tracta només d'arribar a una aplicació que s'executi: també cal poder explicar què s'ha canviat, com s'ha comprovat i per què la decisió correspon a cada *issue*.

## Punt de partida

- Repositori *starter* utilitzat: **ComputerCenterShop_v1_javafx_starter**
- Gestor de base de dades relacional utilitzat: **H2**
- Connector utilitzat: **JDBC H2 2.2.224**
- Entorn de desenvolupament: **Eclipse, Java 25 i Maven**
- Comandament o acció que fem servir per comprovar l'execució: **mvn javafx:run**

> En aquest projecte utilitzem JDBC amb H2. No utilitzem ORM, Hibernate, ObjectDB, MongoDB, serveis externs ni fitxers com a persistència principal.	

## Com treballem cada *issue*

1. Llegim l'objectiu i els criteris d'acceptació de l'*issue*.
2. Acordem què ha de canviar i qui inicia la feina.
3. Fem canvis petits i comprensibles, amb *commits* que expliquin la decisió.
4. Provem el comportament esperat i en guardem una evidència.
5. Actualitzem aquest README amb el resultat, la prova i l'enllaç al *commit* o a la *pull request*.
6. Tanquem l'*issue* només quan l'equip pot explicar individualment la solució aplicada.

## Progrés del backlog

Marqueu una tasca quan la prova i el rastre al repositori estiguin recollits. Els enllaços apunten a l'enunciat, no a una solució.

### M1 · Base JDBC operativa

- [x] [RA2-ISSUE-01 · Preparar el projecte JDBC](issues/RA2-ISSUE-01-preparar-projecte-jdbc.md)
- [x] [RA2-ISSUE-02 · Connector, URL i connexió](issues/RA2-ISSUE-02-revisar-connector-url-connexio.md)
- [x] [RA2-ISSUE-03 · Estructura relacional](issues/RA2-ISSUE-03-crear-estructura-relacional.md)

### M2 · Operacions relacionals principals

- [x] [RA2-ISSUE-04 · Inserció de dades](issues/RA2-ISSUE-04-inserir-producte-preparedstatement.md)
- [x] [RA2-ISSUE-05 · Actualització d'estoc](issues/RA2-ISSUE-05-actualitzar-estoc.md)
- [x] [RA2-ISSUE-06 · Eliminació controlada](issues/RA2-ISSUE-06-eliminar-producte-controlat.md)
- [x] [RA2-ISSUE-07 · Consultes i resultats](issues/RA2-ISSUE-07-consultar-inventari-resultset.md)

### M3 · Robustesa JDBC

- [x] [RA2-ISSUE-08 · Tancament de recursos](issues/RA2-ISSUE-08-tancar-recursos.md)
- [x] [RA2-ISSUE-09 · Transaccions](issues/RA2-ISSUE-09-transaccio-commit-rollback.md)
- [x] [RA2-ISSUE-10 · Procediment amb paràmetres](issues/RA2-ISSUE-10-procediment-parametres.md)
- [x] [RA2-ISSUE-11 · Errors de connexió i operacions](issues/RA2-ISSUE-11-errors-connexio-recursos.md)

### M4 · Documentació i tancament

- [x] [RA2-ISSUE-12 · Documentar l'execució i la configuració](issues/RA2-ISSUE-12-documentar-execucio-configuracio.md)
- [x] [RA2-ISSUE-13 · Preparar el lliurament de la pràctica](issues/RA2-ISSUE-13-lliurament-practica-integradora.md)

## Registre de treball

Dupliqueu aquest bloc per a cada *issue* que completeu. Escriviu amb les vostres paraules i enllaceu només proves i *commits* del vostre repositori.

### RA2-ISSUE-01 · [títol de l'*issue*]

- Estat: comprovat**
- Persona que l'ha iniciat: **[Iker]**
- Problema inicial: **[Calia comprovar que el projecte estigués preparat per treballar amb JDBC i H2.]**
- Decisió aplicada: **[He decidit revisar la configuració del projecte abans de començar a implementar la connexió.]**
- Canvis fets: **[He revisat el fitxer pom.xml i la classe ProductDaoImplJDBC y ha sigut necessari modificar el codi.]**
- Prova realitzada: **[Hem executat el projecte i hem comprovat que s'obre correctament la pantalla inicial.]**
- Evidència: **[https://github.com/ikergonn/ComputerCenterShop_v1_javafx_starterAI/issues/1#issuecomment-7014236235]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He revisat el pom.xml per comprovar que hi havia la dependència H2 i els TODOs de les següents issues.]**
- Ús d'IA, si n'hi ha hagut: **[Hem utilitzat ChatGPT per resoldre dubtes que no entendiem i tambe en algun problema que ens ha surtit al executar eclipse que no te res a veure amb els exercicis.]**### RA2-ISSUE-XX · [títol de l'*issue*]



### RA2-ISSUE-02 · [ Implementar connector, URL i connexio*]

- Estat: comprovat**
- Persona que l'ha iniciat: **[Andy]**
- Problema inicial: **[El mètode connect() estava incomplet i no permetia connectar amb la base de dades H2.]**
- Decisió aplicada: **[He decidit utilitzar DriverManager.getConnection per poder fer la connexió amb la base de dades.]**
- Canvis fets: **[He modificat el mètode connect() de la classe ProductDaoImplJDBC, he mantingut les propietats de sistema i he guardat la connexió a la variable conn.	]**
- Prova realitzada: **[Hem executat el projecte i hem comprovat que ja no surt l'error de la Issue 02 i que ara surt el de la Issue 03.]**
- Evidència: **[https://github.com/ikergonn/ComputerCenterShop_v1_javafx_starterAI/issues/2#issuecomment-7106587529]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He utilitzat DriverManager.getConnection amb la URL, l'usuari i la contrasenya per poder connectar amb H2.]**
- Ús d'IA, si n'hi ha hagut: **[He utilizat la IA per algun dubte que no acababa de entendre.]**


### RA2-ISSUE-03 · [Implementar estructura relacional]

- Estat: comprovat**
- Persona que l'ha iniciat: **[Andy	]**
- Problema inicial: **[El mètode initSchema() estava incomplet i no es creaven les taules de la base de dades.]**
- Decisió aplicada: **[He decidit utilitzar Statement amb try-with-resources per crear les taules i tancar els recursos automàticament.]**
- Canvis fets: **[He modificat el mètode initSchema() de la classe ProductDaoImplJDBC, he creat les taules products i inventory_history amb la clau forana, he creat l'alias STOCK_ALERT_LIMIT i he afegit tres productes inicials.]**
- Prova realitzada: **[Hem executat el projecte i hem comprovat que les dues taules es creen correctament, que l'alerta d'estoc funciona i que els productes no es dupliquen. Ara podem accedir a l'inventari però encara surt l'error de la Issue 07.]**
- Evidència: **[https://github.com/ikergonn/ComputerCenterShop_v1_javafx_starterAI/issues/3#issuecomment-7140245243]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He utilitzat Statement per executar les consultes SQL, crear les taules i afegir els tres productes inicials només si la taula està buida.]**
- Ús d'IA, si n'hi ha hagut: **[Hem utilitzat ChatGPT per resoldre dubtes que no enteníem sobre les consultes SQL]**

### RA2-ISSUE-04 · [Implementar insercio amb PreparedStatement]

- Estat: comprovat**
- Persona que l'ha iniciat: **[Iker]**
- Problema inicial: **[El mètode insertProduct() estava incomplet i no permetia afegir productes a la base de dades.]**
- Decisió aplicada: **[He decidit utilitzar PreparedStatement per inserir productes amb una consulta SQL parametritzada.]**
- Canvis fets: **[He modificat el mètode insertProduct() de la classe ProductDaoImplJDBC, he importat PreparedStatement i he assignat els paràmetres del nom, preu, disponibilitat i estoc.]**
- Prova realitzada: **[Hem revisat el codi per comprovar que la consulta està parametritzada i que executeUpdate() retorna les files afectades. Falta documentar la prova d'inserció.]**
- Evidència: **[https://github.com/ikergonn/ComputerCenterShop_v1_javafx_starterAI/issues/4#issuecomment-7140917564]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He utilitzat PreparedStatement per afegir productes a la base de dades i executeUpdate() per retornar les files afectades.]**
- Ús d'IA, si n'hi ha hagut: **[Hem utilitzat ChatGPT per resoldre dubtes que no enteníem sobre PreparedStatement]**

### RA2-ISSUE-05 · [Implementar actualitzacio d'estoc]

- Estat: comprovat**
- Persona que l'ha iniciat: **[Andy]**
- Problema inicial: **[El mètode updateStock() estava incomplet i no permetia modificar l'estoc ni la disponibilitat dels productes.]**
- Decisió aplicada: **[He decidit utilitzar una sentència UPDATE amb PreparedStatement per modificar l'estoc del producte segons el seu nom.]**
- Canvis fets: **[He modificat el mètode updateStock() de la classe ProductDaoImplJDBC perquè actualitzi l'estoc i la disponibilitat del producte i retorni les files afectades.]**
- Prova realitzada: **[Hem executat el projecte i hem canviat l'estoc del Monitor samsung de 10 a 20 unitats. Després hem posat l'estoc a 0 i hem comprovat des de la base de dades que el camp available passa a FALSE.]**
- Evidència: **[https://github.com/ikergonn/ComputerCenterShop_v1_javafx_starterAI/issues/5#issuecomment-7196371615]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He utilitzat PreparedStatement per actualitzar l'estoc i he fet que el producte estigui disponible quan l'estoc és superior a zero i que deixi d'estar disponible quan és zero.]**
- Ús d'IA, si n'hi ha hagut: **[Hem utilitzat ChatGPT per resoldre dubtes que no enteníem]**

### RA2-ISSUE-06· [Implementar eliminacio de productes]

- Estat: comprovat**
- Persona que l'ha iniciat: **[Iker]**
- Problema inicial: **[El mètode deleteProduct() estava incomplet i no permetia eliminar productes de la base de dades.]**
- Decisió aplicada: **[He decidit utilitzar una sentència DELETE amb PreparedStatement per eliminar els productes segons el seu nom.]**
- Canvis fets: **[He modificat el mètode deleteProduct() de la classe ProductDaoImplJDBC perquè elimini productes, retorni les files afectades i mostri un missatge d'error quan el producte té historial associat.]**
- Prova realitzada: **[Hem executat el projecte i hem eliminat el producte Teclat mecanic. També hem intentat eliminar el SSD 1TB i hem comprovat que no es pot eliminar perquè té historial associat. Finalment hem comprovat que si el producte no existeix retorna 0 files eliminades.]**
- Evidència: **[https://github.com/ikergonn/ComputerCenterShop_v1_javafx_starterAI/issues/6#issuecomment-7196718225]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He utilitzat PreparedStatement per eliminar un producte pel seu nom i executeUpdate() per retornar les files eliminades. També he gestionat l'error dels productes que tenen historial associat.]**
- Ús d'IA, si n'hi ha hagut: **[Hem utilitzat ChatGPT per resoldre dubtes que no enteníem sobre l'eliminació de productes i la gestió dels errors.]**

RA2-ISSUE-07 · [Implementar consulta d'inventari i recorregut de ResultSet]
Estat: comprovat
Persona que l'ha iniciat: [Iker]
Problema inicial: [Els mètodes getInventory(), findProductByName() i mapProduct() estaven incomplets. La taula JavaFX sortia buida i es mostrava l'error "RA2-ISSUE-07 pendent".]
Decisió aplicada: [He decidit fer un SELECT ordenat per id amb Statement per a l'inventari, un SELECT amb PreparedStatement per a la cerca per nom, i un mètode privat mapProduct() que converteix cada fila en un objecte Product. Així el ResultSet no surt mai de la capa DAO: fora només arriben objectes Product.]
Canvis fets: [He modificat getInventory(), findProductByName() i mapProduct() de la classe ProductDaoImplJDBC i he importat Amount. Statement, PreparedStatement i ResultSet es tanquen amb try-with-resources.]
Prova realitzada: [Hem executat el projecte amb mvn clean javafx:run i, en connectar, la taula mostra l'inventari de la base de dades (SSD 1TB i RAM 32GB). Després hem inserit Teclat mecanic des de la UI i la taula s'ha refrescat amb el producte nou (id 4). Hem comprovat amb la consola d'H2 que la taula products té les mateixes files. findProductByName retorna el producte quan existeix i null quan no.]
Evidència: [#7]
Commit o pull request: [fdac6f9 · issue 7 cerrada]
Explicació individual: [He recorregut el ResultSet amb while (resultSet.next()) i per a cada fila he cridat mapProduct(), que llegeix les columnes name, wholesaler_price, available, stock i id i crea el Product. A findProductByName() faig servir if (resultSet.next()) perquè només esperem una fila, i retorno null si no n'hi ha cap.]
Ús d'IA, si n'hi ha hagut: [Hem utilitzat Claude Code com a ajuda per fer el codi i entendre'l.]
RA2-ISSUE-08 · [Tancament de recursos JDBC]
Estat: comprovat

Persona que l'ha iniciat: [Iker]

Problema inicial: [Calia comprovar que tots els mètodes del DAO tanquen les sentències i els ResultSet, i que la connexió es tanca quan acaba el servei.]

Decisió aplicada: [He revisat els mètodes fets de la ISSUE-03 a la ISSUE-07 i tots creen Statement, PreparedStatement i ResultSet dins d'un try-with-resources. He trobat un cas on la connexió es podia quedar oberta: si initSchema() fallava dins del constructor de ProductJdbcService, el servei no es creava i ningú cridava close().]

Canvis fets: [A ProductJdbcService, si initSchema() falla es crida disconnect() abans de llançar l'error. A disconnect() he afegit un finally que deixa conn a null, així es pot cridar dues vegades sense problemes. registerStockChange (ISSUE-09) i evaluateStockAlertWithProcedure (ISSUE-10) encara no estan fets: s'hauran de fer amb el mateix patró.]

Prova realitzada: [Hem provat el cicle de vida del servei: després de close() el DAO ja no té connexió, cridar disconnect() dues vegades no dona error i, si initSchema() falla, la connexió es tanca igualment. També hem comprovat que en tancar la finestra de ComputerCenterShop la base de dades H2 queda alliberada i la podem obrir des de la consola.]

Evidència: [#8] · nota de revisió:

Issue	Mètode	Recursos	Patró de tancament
03	initSchema()	Statement + ResultSet (COUNT)	try-with-resources niats
04	insertProduct()	PreparedStatement	try-with-resources
05	updateStock()	PreparedStatement	try-with-resources
06	deleteProduct()	PreparedStatement	try-with-resources
07	getInventory()	Statement + ResultSet	un sol try-with-resources amb els dos
07	findProductByName()	PreparedStatement + ResultSet	try-with-resources niats
07	mapProduct()	rep el ResultSet, no el crea	el tanca qui el crida
08	disconnect()	Connection	close() + finally amb conn = null
—	ProductJdbcService	connexió del DAO	close() des de stop() de JavaFX; disconnect() si falla el constructor
09 i 10	registerStockChange(), evaluateStockAlertWithProcedure()	encara no fets	s'hauran de fer amb el mateix patró
Cap ResultSet, Statement ni Connection surt del DAO cap al servei, la UI o la demo.

Commit o pull request: [8948a01 · issue 8 cerrada]

Explicació individual: [Amb try-with-resources, Java tanca automàticament els recursos en ordre invers quan surt del bloc, encara que hi hagi una excepció. Cap mètode retorna un ResultSet: es converteix a Product dins del DAO amb mapProduct(). La connexió es tanca a ProductJdbcService.close(), que crida l'aplicació JavaFX al mètode stop(), i a la demo dins del finally.]

Ús d'IA, si n'hi ha hagut: [Hem utilitzat Claude Code com a ajuda per fer el codi i entendre'l.]

RA2-ISSUE-09 · [Transacció commit/rollback]
Estat: comprovat

Persona que l'ha iniciat: [Iker]

Problema inicial: [El mètode registerStockChange() estava incomplet. Calia que el canvi d'estoc i el registre a inventory_history es fessin junts: o les dues coses o cap.]

Decisió aplicada: [He fet una transacció: guardo l'autoCommit anterior, el desactivo, busco el producte, actualitzo l'estoc, insereixo l'historial i faig commit. Si hi ha qualsevol error faig rollback, i al finally torno a deixar l'autoCommit com estava. He afegit una regla: l'estoc no pot quedar negatiu. Com que es comprova després de l'UPDATE, el rollback és el que desfà el canvi.]

Canvis fets: [He modificat registerStockChange() de la classe ProductDaoImplJDBC. Les sentències (SELECT, UPDATE, INSERT) van amb PreparedStatement dins de try-with-resources, com a la ISSUE-08. L'acció de l'historial és ENTRADA si les unitats són positives i SORTIDA si són negatives.]

Prova realitzada: [Cas correcte: RAM 32GB amb +2 unitats passa d'estoc 3 a 5 i apareix el registre "ENTRADA 2" a inventory_history. Cas d'error: RAM 32GB amb -100 unitats dona l'error "quedaria negatiu (-95)" i, després del rollback, l'estoc continua a 5 i l'historial no té cap registre nou. Amb un producte que no existeix també es fa rollback. En tots els casos autoCommit torna a ser true. També ho hem provat des de ComputerCenterShop amb la base de dades real: RAM 32GB +2 → "Transaccio d'estoc confirmada" i l'estoc passa de 3 a 5; RAM 32GB -100 → error "quedaria negatiu (-95)" i l'estoc es queda a 5. La consola d'H2 mostra després un sol registre nou a inventory_history (RAM 32GB ENTRADA 2).]

Evidència: [#9] · registre dels dos casos:

autoCommit inicial = true
[ABANS] RAM 32GB: stock=3 available=true
   historial: (buit)

--- CAS CORRECTE: registerStockChange("RAM 32GB", 2) ---
OK: commit fet | autoCommit = true
[DESPRES DEL CAS CORRECTE] RAM 32GB: stock=5 available=true
   historial: id=1 RAM 32GB ENTRADA 2

--- CAS D'ERROR: registerStockChange("RAM 32GB", -100) ---
ERROR CONTROLAT: L'estoc de 'RAM 32GB' quedaria negatiu (-95). S'ha desfet la transaccio. | autoCommit = true
[DESPRES DEL CAS D'ERROR (rollback)] RAM 32GB: stock=5 available=true
   historial: id=1 RAM 32GB ENTRADA 2

--- CAS D'ERROR: producte inexistent ---
ERROR CONTROLAT: Producte no trobat: Monitor 4K | autoCommit = true
Commit o pull request: [enllaç o identificador]

Explicació individual: [Amb setAutoCommit(false) els canvis no es guarden fins que faig commit(). Si alguna part falla, rollback() desfà tot el que s'havia fet dins de la transacció, també l'UPDATE que ja s'havia executat. El finally s'executa sempre, i així la connexió torna a tenir l'autoCommit original per a les altres operacions.]

Ús d'IA, si n'hi ha hagut: [Hem utilitzat Claude Code com a ajuda per fer el codi i entendre'l.]

### RA2-ISSUE-10 · [títol de l'*issue*]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Andy]**
- Problema inicial: **[Faltava implementar la crida al procediment d'alerta d'estoc.]**
- Decisió aplicada: **[He utilitzat CallableStatement per cridar la funció STOCK_ALERT_LIMIT.]**
- Canvis fets: **[He completat el mètode evaluateStockAlertWithProcedure().]**
- Prova realitzada: **[He provat la RAM 32GB amb 3 unitats i l'aplicació mostra una alerta d'estoc.]**
- Evidència: **[https://github.com/ikergonn/ComputerCenterShop_v1_javafx_starterAI/issues/14]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He utilitzat CallableStatement per comprovar si l'estoc és inferior a 5 unitats.]**
- Ús d'IA, si n'hi ha hagut: **[Nomes per respondre dubtes que no entendiem]**

### RA2-ISSUE-11 · [Errors de connexió i operacions]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Andy]**
- Problema inicial: **[Els missatges d'error eren poc clars.]**
- Decisió aplicada: **[He decidit diferenciar els tipus d'errors.]**
- Canvis fets: **[He modificat el mètode showError() de ShopController.]**
- Prova realitzada: **[He provat una URL incorrecta i he posat text al camp del preu. L'aplicació mostra els errors sense tancar-se.]**
- Evidència: **[enllaç de la issue]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He diferenciat els errors SQL, de dades i d'operacions. També he revisat que la connexió es tanca correctament.]**
- Ús d'IA, si n'hi ha hagut: **[He utilitzat ChatGPT per resoldre dubtes sobre els errors.]**

### RA2-ISSUE-12 · [Documentar l'execució i la configuració]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Andy]**
- Problema inicial: **[Faltava completar el README.]**
- Decisió aplicada: **[He decidit afegir la informació que faltava.]**
- Canvis fets: **[He actualitzat el README amb les issues fetes, els passos d'execució i els límits del projecte.]**
- Prova realitzada: **[He comprovat que el projecte funciona amb Maven.]**
- Evidència: **[enllaç de la issue]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He explicat com executar el projecte i quines eines he utilitzat.]**
- Ús d'IA, si n'hi ha hagut: **[He utilitzat ChatGPT per resoldre dubtes que no entenia.]**

### RA2-ISSUE-13 · [Preparar lliurament de pràctica integradora]

- Estat: **comprovat**
- Persona que l'ha iniciat: **[Andy]**
- Problema inicial: **[Faltava revisar el projecte abans del lliurament.]**
- Decisió aplicada: **[He decidit revisar el codi i comprovar el funcionament.]**
- Canvis fets: **[He eliminat els comentaris TODO que ja estaven resolts.]**
- Prova realitzada: **[He comprovat la connexió, la inserció d'un producte i l'actualització de l'estoc.]**
- Evidència: **[enllaç de la issue]**
- *Commit* o *pull request*: **[enllaç o identificador]**
- Explicació individual: **[He revisat els TODOs i he explicat les eines JDBC utilitzades al projecte.]**
- Ús d'IA, si n'hi ha hagut: **[He utilitzat ChatGPT per resoldre dubtes que no entenia.]**



## Proves que hem de poder repetir
 ### Execució de l'aplicació JavaFX

1. Obrir el projecte amb Eclipse.
2. Executar el projecte amb Maven i el goal `javafx:run`.
3. Prémer el botó Connectar.
4. Comprovar que es carreguen els productes de la base de dades H2.

La connexió es fa amb JDBC i una base de dades H2 local.

| Cas que comprovem | Dades o condicions inicials | Resultat observat | Evidència |
| --- | --- | --- | --- |
| Arrencada del projecte | **[completeu]** | **[completeu]** | **[enllaç]** |
| Operació de modificació | **[completeu]** | **[completeu]** | **[enllaç]** |
| Consulta de dades | **[completeu]** | **[completeu]** | **[enllaç]** |
| Cas d'error controlat | **[completeu]** | **[completeu]** | **[enllaç]** |
| Operació agrupada o transacció | **[completeu]** | **[completeu]** | **[enllaç]** |

## Decisions i dubtes de l'equip

| Data | *Issue* | Decisió o dubte | Com s'ha resolt | Referència |
| --- | --- | --- | --- | --- |
| **[AAAA-MM-DD]** | **[RA2-ISSUE-XX]** | **[completeu]** | **[completeu]** | **[enllaç]** |

## Ús responsable d'IA

El nivell previst és **IA-1**: podeu usar eines d'IA com a suport per entendre conceptes, formular hipòtesis o revisar una explicació. No substitueixen les proves del projecte ni l'explicació individual.

Si n'heu fet ús, anoteu a l'*issue* corresponent què heu preguntat, què heu contrastat amb el projecte i quina decisió final heu pres. No enganxeu una resposta d'IA com si fos una prova de funcionament.

## Abans de donar la pràctica per preparada

- [ ] Els *issues* P0 tenen un resultat comprovat o una incidència explicada.
- [ ] El repositori conté *commits* que permeten seguir el treball de l'equip.
- [ ] Les proves de funcionament tenen evidències enllaçades.
- [ ] Les decisions sobre connector, consultes, recursos, transaccions i procediments estan explicades amb paraules pròpies.
- [ ] Tots dos integrants poden defensar individualment les decisions tècniques del repositori.
- [ ] El README no inclou solucions copiades ni contingut fora de l'abast de RA2.

---

*Aquesta plantilla és un suport per documentar el treball. El que acredita el procés és el repositori de l'equip, amb els seus canvis, proves, decisions i explicacions.*
