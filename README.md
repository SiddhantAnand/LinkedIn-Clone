# LinkedIn Clone — Spring Boot Microservices

A LinkedIn-inspired social network backend built with a microservices architecture using Spring Boot, Spring Cloud, and Netflix Eureka.

## Architecture Overview

```
Client
  │
  ▼
API Gateway (port 8080)          ← JWT authentication filter
  ├──▶ User Service    (port 9092)   ← PostgreSQL
  ├──▶ Post Service    (port 9091)   ← PostgreSQL + Feign → Connection Service
  └──▶ Connection Service (port 9030) ← Neo4j

Discovery Service (port 8761)    ← Eureka Server (all services register here)
```

All inter-service routing is handled by the API Gateway, which validates JWT tokens before forwarding requests. Services discover each other via the Eureka discovery service.

## Services

| Service | Port | Description |
|---|---|---|
| [discovery-service](./discovery-service/README.md) | 8761 | Netflix Eureka service registry |
| [api-gateway](./api-gateway/README.md) | 8080 | Spring Cloud Gateway — routing & JWT auth |
| [user-service](./user-service/README.md) | 9092 | User registration, login, JWT issuance |
| [post-service](./post-service/README.md) | 9091 | Posts and likes |
| [connection-service](./connection-service/README.md) | 9030 | Follower/connection graph |

## Tech Stack

- **Java 21**
- **Spring Boot 4.1.0**
- **Spring Cloud 2025.1.2** (Gateway WebFlux, Netflix Eureka)
- **Maven**
- **PostgreSQL** — user-service, post-service
- **Neo4j** — connection-service
- **JWT (jjwt 0.12.x / 0.13.x)**
- **Lombok**, **ModelMapper**, **Spring Actuator**

## Prerequisites

| Tool | Version |
|---|---|
| JDK | 21+ |
| Maven | 3.9+ |
| PostgreSQL | 14+ |
| Neo4j | 5+ |

## Running the Project

### 0. Configuration files

Several services store credentials in their config files. These files are **gitignored** — you must create them from the provided examples before starting the services.

| Service | Example file | Real file to create |
|---|---|---|
| api-gateway | `api-gateway/src/main/resources/application.yaml.example` | `application.yaml` |
| user-service | `user-service/src/main/resources/application.properties.example` | `application.properties` |
| post-service | `post-service/src/main/resources/application.properties.example` | `application.properties` |
| connection-service | `connection-service/src/main/resources/application.yaml.example` | `application.yaml` |

```bash
cp api-gateway/src/main/resources/application.yaml.example        api-gateway/src/main/resources/application.yaml
cp user-service/src/main/resources/application.properties.example user-service/src/main/resources/application.properties
cp post-service/src/main/resources/application.properties.example post-service/src/main/resources/application.properties
cp connection-service/src/main/resources/application.yaml.example connection-service/src/main/resources/application.yaml
```

Fill in each file with your own credentials. Make sure `jwt.secretKey` is set to the **same value** in both `api-gateway` and `user-service`.

---

> **Important:** Services must be started in the order below — the discovery service must be up before any other service registers with it.

### 1. Databases

Start PostgreSQL and Neo4j locally (or via Docker):

```bash
# PostgreSQL
docker run -d --name postgres \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=yourpassword \
  -p 5432:5432 postgres:16

# Create the two required databases
psql -U postgres -c "CREATE DATABASE \"linkedInUsers\";"
psql -U postgres -c "CREATE DATABASE \"linkedInPost\";"

# Neo4j
docker run -d --name neo4j \
  -e NEO4J_AUTH=neo4j/Welcome@135 \
  -p 7474:7474 -p 7687:7687 neo4j:5
```

### 2. Start Services (in order)

```bash
# 1. Discovery Service
cd discovery-service && ./mvnw spring-boot:run

# 2. API Gateway
cd api-gateway && ./mvnw spring-boot:run

# 3. Application Services (order doesn't matter once discovery is up)
cd user-service       && ./mvnw spring-boot:run
cd post-service       && ./mvnw spring-boot:run
cd connection-service && ./mvnw spring-boot:run
```

### 3. Verify

- Eureka Dashboard: http://localhost:8761
- API Gateway health: http://localhost:8080/actuator/health

## API Routes (via Gateway)

| Method | Path | Auth Required | Service |
|---|---|---|---|
| POST | `/api/v1/users/**` | No | user-service |
| `*` | `/api/v1/posts/**` | Yes | post-service |
| `*` | `/api/v1/connections/**` | Yes | connection-service |
