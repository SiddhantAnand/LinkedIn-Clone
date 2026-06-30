# User Service

Handles user accounts, authentication, and JWT issuance.

## Port

`9092` (context path: `/users`)

## Responsibilities

- **Sign up** — create a new user, store a BCrypt-hashed password.
- **Login** — validate credentials and return a signed JWT.
- Exposes user profile data to other services.

## Endpoints (relative to gateway: `/api/v1/users`)

| Method | Path | Description |
|---|---|---|
| POST | `/signup` | Register a new user |
| POST | `/login` | Authenticate and receive a JWT |

## Configuration Setup

`application.properties` is **gitignored** because it contains the database credentials and JWT secret. Use the provided example to create your local copy:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Then edit `application.properties` and fill in:
- `spring.datasource.username` / `spring.datasource.password` — your PostgreSQL credentials
- `jwt.secretKey` — a strong secret; **must match the key set in api-gateway**

## Database

**PostgreSQL**

| Property | Default Value |
|---|---|
| URL | `jdbc:postgresql://localhost:5432/linkedInUsers` |
| DDL mode | `update` (schema managed by Hibernate) |

Create the database before first run:
```sql
CREATE DATABASE "linkedInUsers";
```

## Dependencies

- Spring Web MVC, Spring Data JPA
- PostgreSQL driver
- `io.jsonwebtoken:jjwt 0.13.0`
- Lombok, ModelMapper, Spring Actuator, Eureka Client

## Running

Ensure PostgreSQL is running and `linkedInUsers` database exists, then:

```bash
./mvnw spring-boot:run
```
