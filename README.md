# Todo Backend

Backend for a Kanban-style todo app, built with Java 21 and Spring Boot.

It started as a single Spring Boot application (`todoboard`) and is being split into microservices with Spring Cloud.

## Modules

| Module | Role | Status |
|--------|------|--------|
| [`todoboard`](todoboard/) | Main API: JWT auth, boards, cards, roles, admin. Uses PostgreSQL. | Working |
| [`external-todo-service`](external-todo-service/) | Fetches todos from [DummyJSON](https://dummyjson.com) for the import feature. | In progress |
| [`eureka-server`](eureka-server/) | Service discovery with Netflix Eureka. | Not configured yet |
| [`api-gateway`](api-gateway/) | Single entry point for the frontend, with Spring Cloud Gateway. | Not configured yet |

Each module is a standalone Maven project with its own `pom.xml` and Maven wrapper.

## Target architecture

```text
React frontend
      │
      ▼
 api-gateway
      │
      ▼
 todoboard ──────────► external-todo-service ──► DummyJSON
 (PostgreSQL)

 All services register with eureka-server and find each other by name.
```

- The gateway receives requests from the frontend and routes them to `todoboard`.
- `todoboard` calls `external-todo-service` directly and finds it through Eureka. Calls between services do not go through the gateway.
- Only `todoboard` has a database. `external-todo-service` stores no data of its own.

## Tech stack

- **Java 21**, **Maven**
- **Spring Boot 4** (`todoboard` on 4.1, the new services on 4.2)
- **Spring Cloud 2026.0**: Netflix Eureka, Gateway
- **Spring Security** with **JWT**, **Spring Data JPA**, **PostgreSQL**
- **RestClient** for HTTP calls

## Running locally

Right now only `todoboard` runs end to end. For setup (database, `.env`, run command) see [todoboard/README.md](todoboard/README.md).

Once the services are connected, the start order will be:

1. `eureka-server`
2. `external-todo-service`
3. `todoboard`
4. `api-gateway`
