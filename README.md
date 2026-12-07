# Budget App

A personal budget manager built for the *Programmazione Avanzata* (Advanced Programming) course at the
University of Pisa (2024).

The project has two parts that talk over HTTP/JSON:

| Folder | What it is | Stack |
|---|---|---|
| [`budgetapplicazione/`](budgetapplicazione) | desktop client: login, registration, list of transactions, new transaction form | Java, JavaFX 21, Gson |
| [`budgetservice/`](budgetservice) | REST service that stores users and transactions | Java 17, Spring Boot 3.2, Spring Data JPA, MySQL |
| [`doc/`](doc) | project report (PDF, in Italian) | |

## REST API

| Method | Path | Description |
|---|---|---|
| `POST` | `/api/users/register` | create a user |
| `POST` | `/api/users/login` | log in |
| `GET` | `/api/users/{id}` | read a user |
| `POST` | `/api/transactions/user/{userId}` | add a transaction |
| `GET` | `/api/transactions/user/{userId}` | list the transactions of a user |
| `GET` | `/api/transactions/{id}` | read a transaction |
| `DELETE` | `/api/transactions/user/{userId}/transactions/{transactionId}` | delete a transaction |
| `POST` | `/api/db/init` | create the tables and load sample data from `init-db.txt` |

## Running it

1. Start a local MySQL server; the service connects to `localhost:3306` with the credentials in
   `budgetservice/src/main/resources/application.properties` (`root` / `root` by default — change them for your setup).
2. Start the service (port 8080):
   ```bash
   cd budgetservice
   ./mvnw spring-boot:run
   ```
3. Optionally load the sample user and transactions: `curl -X POST http://localhost:8080/api/db/init`
4. Start the client:
   ```bash
   cd budgetapplicazione
   ./mvnw javafx:run
   ```

## Tests

```bash
cd budgetapplicazione && ./mvnw test
```
