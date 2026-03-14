# Digital Wallet Transaction System

A Spring Boot web application to record and view wallet transactions with basic business validation.

## Tech Stack

- Java 25
- Spring Boot 4.0.3
- Spring Web
- Spring Data JPA
- Thymeleaf
- H2 in-memory database
- Maven

## Features

- Add wallet transactions from a web form
- Supports `Credit` and `Debit` transaction types
- Auto-generates transaction timestamp
- Shows complete transaction log on the home page
- Business validations:
- Amount must be greater than 0
- Debit is blocked when wallet balance is insufficient

## Project Structure

- `src/main/java/com/cscornor/helloapp/controller/TransactionController.java` : Handles web routes (`/`, `/save`)
- `src/main/java/com/cscornor/helloapp/service/TransactionService.java` : Business logic and validation
- `src/main/java/com/cscornor/helloapp/repository/TransactionRepository.java` : JPA repository
- `src/main/java/com/cscornor/helloapp/model/Transaction.java` : JPA entity
- `src/main/resources/templates/index.html` : Thymeleaf UI
- `src/main/resources/application.properties` : DB and JPA configuration

## Prerequisites

- JDK 25
- Maven 3.9+ (or use Maven Wrapper `mvnw`)

## Run Locally

### Windows (Maven Wrapper)

```bat
mvnw.cmd spring-boot:run
```

### Any OS (Maven installed)

```bash
mvn spring-boot:run
```

App URL:

- `http://localhost:8080/`

## Build and Test

```bash
mvn clean test
mvn clean package
```

## H2 Database

Configured as in-memory DB in `application.properties`:

- URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: empty
- H2 Console: enabled

You can open:

- `http://localhost:8080/h2-console`

JDBC URL in console: `jdbc:h2:mem:testdb`

## API/Web Endpoints

- `GET /` : Displays transaction form and transaction log
- `POST /save` : Saves a transaction and redirects to home

## Validation Rules

- `amount <= 0` -> rejected with message `Amount must be positive`
- `Debit` amount greater than computed wallet balance -> rejected with message `Insufficient Balance`

## Notes

- Data is not persisted after application restart because H2 is in-memory.
- Wallet balance is computed from existing transaction history for the same `walletId`.
