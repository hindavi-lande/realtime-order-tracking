# Real-Time Order Tracking System

Spring Boot service demonstrating a real-time use case: tracking a delivery order's
status/location and pushing live updates to subscribed clients over WebSocket (STOMP),
backed by a PostgreSQL schema managed with Flyway migrations.

## Stack

- Java 17, Spring Boot 3.3
- Spring Web (REST), Spring Data JPA
- Spring WebSocket + STOMP + SockJS (real-time push)
- PostgreSQL + Flyway (versioned schema migrations)
- Lombok, Spring Validation, Actuator

## Project layout

```
src/main/java/com/synth/ordertracking/
  config/        WebSocket (STOMP) configuration
  controller/    REST endpoints + global exception handling
  dto/           request/response payloads
  entity/        JPA entities (Order, OrderStatusHistory)
  enums/         OrderStatus
  repository/    Spring Data repositories
  service/       business logic, order code generation
  websocket/     publishes order updates to STOMP topics
src/main/resources/
  application.yml
  db/migration/  Flyway SQL migrations (V1, V2, V3...)
```

## Run locally

1. Start Postgres (exposed on host port 5433 to avoid clashing with other local Postgres containers):
   ```
   docker compose up -d
   ```
2. Run the app (Flyway migrates the schema automatically on startup):
   ```
   ./mvnw spring-boot:run
   ```
3. API is on `http://localhost:8080`, WebSocket endpoint on `ws://localhost:8080/ws`.

## REST API

- `POST /api/orders` — create an order
  ```json
  { "customerName": "Asha Patil", "customerPhone": "+91-9000000001", "deliveryAddress": "221B Baker Street" }
  ```
- `GET /api/orders/{orderCode}` — fetch current order state
- `PATCH /api/orders/{orderCode}/status` — update status/location, broadcasts the change
  ```json
  { "status": "OUT_FOR_DELIVERY", "note": "Picked up by rider", "lat": 18.52, "lng": 73.85 }
  ```

## Real-time updates

Clients connect to `/ws` (SockJS) and subscribe to `/topic/orders/{orderCode}`.
Every status/location update from the REST API is broadcast to that topic immediately,
so any subscribed dashboard, delivery app, or customer-facing tracker updates live
without polling.

## Flyway migrations

- `V1__create_orders_table.sql` — orders table + indexes
- `V2__create_order_status_history_table.sql` — audit trail of status changes
- `V3__seed_sample_orders.sql` — sample seed data

Add new migrations as `V{n}__description.sql` under `src/main/resources/db/migration`.
Never edit an already-applied migration — add a new versioned file instead.

## Tests

`./mvnw test` runs an integration test against an in-memory H2 database (PostgreSQL
compatibility mode) with the same Flyway migrations applied.
