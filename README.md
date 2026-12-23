# Rental Management System

Spring Boot foundation for a family rental management application.

## Project overview

The system will eventually automate:

- Tenant agreement expiry tracking
- Monthly water-bill calculations
- Tenant history
- Signed agreement references

Sprint 0 contains infrastructure only. Business entities and CRUD APIs will be
introduced incrementally in later sprints.

## Technology stack

- Java 21
- Spring Boot 3.x
- Maven
- PostgreSQL
- Spring Data JPA and Hibernate
- Lombok
- Bean Validation
- Spring Boot Actuator

## PostgreSQL configuration

The database and tables already exist. The application does not create or
modify the schema. Hibernate validates mappings using:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

Configure credentials through environment variables:

```bash
export DATABASE_URL=jdbc:postgresql://localhost:5432/rental_management
export DATABASE_USERNAME=your_postgres_user
export DATABASE_PASSWORD=your_postgres_password
```

No secrets should be committed to the repository.

## Run locally

```bash
mvn spring-boot:run
```

The application runs at `http://localhost:3000`.

## Test

```bash
mvn test
```

## Endpoints

Sprint 0 exposes only:

```text
GET /api/health
GET /actuator/health
```

Both endpoints are intended for local checks and deployment health probes.

## Package structure

```text
com.sapthagiri.rentalmanagement
├── common
├── config
├── controller
├── dto
├── email
├── entity
├── exception
├── mapper
├── repository
├── scheduler
├── security
├── service
└── util
```
