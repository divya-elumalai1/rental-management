# Architecture

The backend follows a layered structure:

```text
Controller -> Service -> Repository -> PostgreSQL
```

## Responsibilities

- `controller`: HTTP endpoints and request orchestration
- `service`: business use cases and transaction boundaries
- `repository`: persistence access
- `entity`: JPA mappings for existing database tables
- `dto`: API contracts; entities must not be exposed
- `mapper`: entity/DTO conversions
- `exception`: domain exceptions and global error handling
- `config`: framework and application configuration
- `security`: authentication and authorization
- `scheduler`: scheduled background jobs
- `email`: notification delivery
- `common` and `util`: narrowly scoped shared components

Sprint 0 intentionally contains no domain business logic.
