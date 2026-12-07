<div align="center">

# 💰 Budget App

**A personal budget manager: a JavaFX desktop client talking to a Spring Boot REST service backed by MySQL.**

[**Report (PDF, Italian)**](doc/BudgetApplication.pdf) · [Screenshots](#screenshots) · [Architecture](#architecture) · [REST API](#rest-api) · [Running it](#running-it)

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![JavaFX](https://img.shields.io/badge/JavaFX-21-007396?logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-6DB33F?logo=springboot&logoColor=white)
![Spring Data JPA](https://img.shields.io/badge/Spring_Data_JPA-6DB33F?logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white)

![Transactions list](docs/images/transactions.jpg)

</div>

Built for the *Programmazione Avanzata* (Advanced Programming) course at the University of Pisa (2024).
Users register, log in, and then list, add and delete their own transactions.

## What's inside

The project has two parts that talk over HTTP/JSON:

| Folder | What it is | Stack |
|---|---|---|
| [`budgetapplicazione/`](budgetapplicazione) | desktop client: login, registration, list of transactions, new transaction form | Java, JavaFX 21, Gson |
| [`budgetservice/`](budgetservice) | REST service that stores users and transactions | Java 17, Spring Boot 3.2, Spring Data JPA, MySQL |
| [`doc/`](doc) | project report (PDF, in Italian) | |

## Screens

| Screen | What it does |
|---|---|
| **Welcome** | the start button calls `POST /api/db/init` (creates the database and loads the sample data if missing), then opens the login |
| **Login** | e-mail and password; "Registrati" opens the registration form |
| **Registration** | creates a new user |
| **Transactions** | the user's transactions (description, amount, date), each with a delete button, and "Aggiungi Transazione" |
| **New transaction** | description, amount and date, saved for the logged-in user |

## Screenshots

From the project report.

| Welcome | Login |
|---|---|
| ![Welcome screen](docs/images/welcome.jpg) | ![Login screen](docs/images/login.jpg) |

| New transaction |
|---|
| ![New transaction form](docs/images/new-transaction.jpg) |

## Architecture

![Architecture: JavaFX client, Spring Boot REST service, MySQL](docs/images/architecture.png)

The client sends asynchronous requests with `java.net.http.HttpClient` and parses the JSON with Gson. After a
successful login the client keeps the user id and sends it in the path of every transaction request. The service maps
the `users` and `transactions` tables with JPA entities and Spring Data repositories.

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

## Built with

Java 17 and Spring Boot 3.2 (Spring Web, Spring Data JPA, MySQL Connector/J) for the service; JavaFX 21 with FXML
and CSS, `java.net.http.HttpClient` and Gson for the client; JUnit 5 and Mockito for the client tests; Maven wrapper
in both projects.

## Running it

1. Start a local MySQL server; the service connects to `localhost:3306` with the credentials in
   `budgetservice/src/main/resources/application.properties` (`root` / `root` by default — change them for your setup).
2. Start the service (port 8080):
   ```bash
   cd budgetservice
   ./mvnw spring-boot:run
   ```
3. Optionally load the sample user and transactions: `curl -X POST http://localhost:8080/api/db/init`
   (the client's welcome button sends the same request).
4. Start the client:
   ```bash
   cd budgetapplicazione
   ./mvnw javafx:run
   ```

## Tests

```bash
cd budgetapplicazione && ./mvnw test
```

## Credits

Individual project by Jad Mahmoud for the *Programmazione Avanzata* course, Department of Information Engineering,
University of Pisa (academic year 2023/2024).
