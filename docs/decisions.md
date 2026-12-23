# Architectural Decisions

## ADR-001: Validate the existing database schema

The PostgreSQL database already exists and is managed independently from the
application. Hibernate therefore uses `ddl-auto=validate` rather than creating
or changing tables.

## ADR-002: Use layered architecture

Controllers remain thin and delegate use cases to services. Repositories are
the only application layer that communicates with persistence.

## ADR-003: Use DTOs at API boundaries

JPA entities represent persistence concerns and must not become public API
contracts. DTOs will be introduced with the first business feature.
