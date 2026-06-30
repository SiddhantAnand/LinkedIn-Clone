# Connection Service

Manages the social connection graph (followers / connections) using **Neo4j** as the backing store. Graph nodes represent `Person` entities; relationships represent connections between them.

## Port

`9030` (context path: `/connections`)

## Responsibilities

- Send and accept connection requests.
- Retrieve a user's first-degree connections.
- Exposes connection data consumed by Post Service (via Feign) to build personalised feeds.

## Endpoints (relative to gateway: `/api/v1/connections`)

| Method | Path | Description |
|---|---|---|
| POST | `/request/{userId}` | Send a connection request |
| POST | `/accept/{userId}` | Accept a connection request |
| GET | `/` | Get connections of the current user |

## User Context

`UserInterceptor` reads the `X-User-Id` header forwarded by the gateway and stores it in `UserContextHolder`.

## Configuration Setup

`application.yaml` is **gitignored** because it contains the Neo4j password. Use the provided example to create your local copy:

```bash
cp src/main/resources/application.yaml.example src/main/resources/application.yaml
```

Then edit `application.yaml` and fill in `spring.neo4j.authentication.password`.

## Database

**Neo4j**

| Property | Default Value |
|---|---|
| Bolt URI | `bolt://localhost:7687` |
| Username | `neo4j` |
| Password | *(set in your local `application.yaml`)* |

Start Neo4j via Docker (replace `<your_password>` with the value you chose):
```bash
docker run -d --name neo4j \
  -e NEO4J_AUTH=neo4j/<your_password> \
  -p 7474:7474 -p 7687:7687 neo4j:5
```

## Dependencies

- Spring Web MVC, Spring Data Neo4j
- `io.jsonwebtoken:jjwt 0.12.6`
- Lombok, Spring Actuator, Eureka Client

## Running

```bash
./mvnw spring-boot:run
```
