# Database

PostgreSQL owns the database schema.

Existing tables:

- `owner`
- `house`
- `tenant`
- `water_reading`

The application uses Hibernate validation only:

```properties
spring.jpa.hibernate.ddl-auto=validate
```

The application must never automatically create, update, or delete tables.
Database migrations will be handled separately when a migration strategy is
formally selected.
