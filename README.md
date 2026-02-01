# Vending Machine API System

Progetto sviluppato in **Java** con framework **Spring Boot** per la gestione di una rete di distributori automatici. 

## Stack Tecnologico
* **Linguaggio:** Java 25
* **Framework:** Spring Boot 3
* **Persistence:** Spring Data JPA
* **Database:** PostgreSQL
* **Utility:** Lombok, Maven, Swagger UI

## Funzionalità Principali
* **Gestione Finanziaria in Centesimi:** Per garantire la massima precisione ed evitare errori di arrotondamento dei tipi decimali. 
* **Integrità Transazionale:** Il processo di acquisto (`buyProduct`) è protetto dall'annotazione `@Transactional`. Questo garantisce che la detrazione del saldo e il decremento della merce avvengano come un'unica operazione.
* **ID Composti e Logica Slot:** Gli slot sono identificati univocamente tramite una logica "parlante": `VMID:{ID_Distributore}-{Numero_Slot}`, facilitando la manutenzione e la ricerca.
* **Validazione Input:** Implementazione di controlli rigorosi sulla validazione delle monete (tagli accettati: 5, 10, 20, 50, 100, 200 cent) e sullo stato di attivazione dei prodotti.

## Documentazione API (Swagger)
L'integrazione con **Swagger UI** permette di testare le API in tempo reale. Una volta avviato il progetto, la documentazione è raggiungibile a:
`http://localhost:8080/swagger-ui/index.html`

## ⚙️ Configurazione e Avvio
1. **Database**: Creare un database PostgreSQL denominato `vendingmachine_db`.
2. **Configurazione**: Aggiornare le credenziali di accesso (`spring.datasource.username` e `password`) nel file `src/main/resources/application.properties`.
3. **Build**: Compilare il progetto tramite Maven:
   ```bash
   mvn clean install
