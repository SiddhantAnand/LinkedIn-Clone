# API Gateway

Single entry point for all client requests. Built with Spring Cloud Gateway (WebFlux / reactive). Responsibilities:

- **Route** incoming requests to the correct downstream service via Eureka load-balancing (`lb://SERVICE-NAME`).
- **Authenticate** requests using a JWT `AuthenticationFilter` before they reach the protected services.

## Port

`8080`

## Routes

| Route ID | Path Prefix | Upstream Service | Auth Filter |
|---|---|---|---|
| user-service | `/api/v1/users/**` | `lb://USER-SERVICE` | No |
| post-service | `/api/v1/posts/**` | `lb://POST-SERVICE` | Yes |
| connection-service | `/api/v1/connections/**` | `lb://CONNECTION-SERVICE` | Yes |

`StripPrefix=2` removes `/api/v1` before forwarding so downstream services only see their own path segments.

## JWT Authentication

`AuthenticationFilter` validates the `Authorization: Bearer <token>` header on every protected route. The secret key must match the one used by user-service to sign tokens.

## Configuration Setup

`application.yaml` is **gitignored** because it contains the JWT secret. Use the provided example to create your local copy:

```bash
cp src/main/resources/application.yaml.example src/main/resources/application.yaml
```

Then edit `application.yaml` and set a strong value for `jwt.secretKey`. The **same key must be set in user-service**.

## Dependencies

- `spring-cloud-starter-gateway-server-webflux`
- `spring-cloud-starter-netflix-eureka-client`
- `io.jsonwebtoken:jjwt-api/impl/jackson 0.12.6`
- Lombok, Spring Actuator

## Prerequisites

- Discovery Service must be running at `http://localhost:8761`

## Running

```bash
./mvnw spring-boot:run
```
