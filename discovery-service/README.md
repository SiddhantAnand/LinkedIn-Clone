# Discovery Service

Netflix Eureka service registry. Every other microservice registers here on startup, and the API Gateway uses it to resolve service instances by name (load-balanced routing).

## Port

`8761`

## Key Configuration (`application.yaml`)

```yaml
server:
  port: 8761

eureka:
  client:
    register-with-eureka: false   # does not register itself
    fetch-registry: false         # does not fetch registry from another Eureka
```

## Dependencies

- `spring-cloud-starter-netflix-eureka-server`
- Spring Boot 4.1.0 / Spring Cloud 2025.1.2 / Java 21

## Running

```bash
./mvnw spring-boot:run
```

## Verify

Open the Eureka dashboard at http://localhost:8761 — registered services will appear here once they start.
