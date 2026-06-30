# Post Service

Manages posts and likes. Protected by the API Gateway's JWT authentication filter — all requests arrive with a resolved user ID already extracted from the token.

## Port

`9091` (context path: `/posts`)

## Responsibilities

- Create, read, update, delete posts.
- Like / unlike posts (`PostLikes`).
- Calls **Connection Service** via OpenFeign (`ConnectionClient`) to enrich feed data with connection information.

## Endpoints (relative to gateway: `/api/v1/posts`)

| Method | Path | Description |
|---|---|---|
| POST | `/` | Create a post |
| GET | `/` | Get posts (feed) |
| PUT | `/{id}` | Update a post |
| DELETE | `/{id}` | Delete a post |
| POST | `/{id}/like` | Like a post |
| DELETE | `/{id}/like` | Unlike a post |

## User Context

`UserInterceptor` reads the `X-User-Id` header (injected by the gateway after JWT validation) and stores it in `UserContextHolder` so services know who the authenticated caller is.

## Configuration Setup

`application.properties` is **gitignored** because it contains database credentials. Use the provided example to create your local copy:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Then edit `application.properties` and fill in `spring.datasource.username` / `spring.datasource.password`.

## Database

**PostgreSQL**

| Property | Default Value |
|---|---|
| URL | `jdbc:postgresql://localhost:5432/linkedInPost` |
| DDL mode | `update` |

Create the database before first run:
```sql
CREATE DATABASE "linkedInPost";
```

## Dependencies

- Spring Web MVC, Spring Data JPA
- PostgreSQL driver
- OpenFeign (`FeignClientInterceptor` for forwarding auth headers)
- Lombok, ModelMapper, Spring Actuator, Eureka Client

## Prerequisites

- PostgreSQL running with `linkedInPost` database
- Discovery Service running (for Feign to resolve `connection-service`)

## Running

```bash
./mvnw spring-boot:run
```
