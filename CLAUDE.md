# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run Commands

- **Build**: `./mvnw clean package` (or `mvnw.cmd clean package` on Windows)
- **Run**: `./mvnw spring-boot:run`
- **Run tests**: `./mvnw test`
- **Run single test**: `./mvnw test -Dtest=BanqueApplicationTests`

## Tech Stack

- **Java 17** / **Spring Boot 4.0.3**
- **PostgreSQL** database (requires configuration in `application.properties` — currently only `spring.application.name` is set)
- **Thymeleaf** for server-side HTML rendering (`src/main/resources/templates/`)
- **Lombok** for getters/setters (`@Getter`, `@Setter`)
- **Spring Integration + RabbitMQ (AMQP)** dependencies present but not yet used
- **Maven Wrapper** included (`mvnw` / `mvnw.cmd`)

## Architecture

This is a simple banking web application with a single-page Thymeleaf UI. The domain language is **French**.

**Layered structure** under `org.example.banque`:
- `entity/` — JPA entities (e.g., `Personne` with id, nom, numeroCompte, solde)
- `repository/` — Spring Data JPA repositories (e.g., `PersonneRepository`)
- `service/` — Business logic (e.g., `PersonneService` handles depot/retrait/virement)
- `controller/` — Spring MVC controllers serving Thymeleaf views

**Key business operations** (all in `PersonneService`):
- `ajouterPersonne` — create account holder
- `depot` — deposit money into an account
- `retrait` — withdraw money (checks sufficient balance)
- `virement` — transfer between two accounts

All monetary values use `BigDecimal`. The controller is a `@Controller` (not `@RestController`) — it returns Thymeleaf view names, not JSON.

## Known Issues in Current Code

- `PersonneRepository.java:10` — interface declaration is missing the name `PersonneRepository` (reads `public interface  extends ...`)
- `BanqueController.java:37` — stray `PersonneRepository` text in the `depot` method parameter list
- `Personne.java:40` — `setNumeroCompte` is a no-op (assigns `this.numeroCompte = this.numeroCompte` instead of the parameter)
- Database connection properties (URL, username, password) are not configured in `application.properties`
