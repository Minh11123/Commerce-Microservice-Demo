# CommerceStack – E-commerce Microservice Platform

This project demonstrates a set of Spring Boot microservices.

### API Composition

The new `aggregator-service` demonstrates the API Composition Service – Aggregator Pattern by calling the `order-service` and `customer-service` to build consolidated order views exposed at `/aggregation/orders`.

### Implemented Design Patterns

* **API Gateway Pattern:** The `gateway-service` centralizes ingress traffic, applies cross-cutting concerns like JWT authentication, and routes requests to downstream services.
* **Service Registry Pattern:** The `discovery-service` (Eureka) keeps a registry of available instances so services can discover each other dynamically.
* **Saga Pattern (Event-Driven Orchestration):** The `order`, `payment`, `inventory`, and `refund` services exchange Kafka events (`order-created`, `payment-completed`, `payment-failed`, `refund-requested`, `payment-refunded`) to coordinate distributed transactions and compensating actions.
* **Observer/Event-Driven Pattern:** Services such as `payment-service`, `inventory-service`, and `refund-service` subscribe to Kafka topics emitted by `order-service`, reacting to state changes without tight coupling.
* **Repository Pattern:** Domain services leverage Spring Data JPA repositories to encapsulate persistence logic for aggregates such as orders, payments, inventory records, and job postings.
* **API Composition / Aggregator Pattern:** The `aggregator-service` composes responses from multiple microservices to provide consolidated order views for dashboard scenarios.

### Implemented Business Capabilities

* **Authentication & User Management:** The `auth` service handles user registration, login, password hashing, and JWT issuance for secured flows.
* **Customer Profiles:** The `customer-service` exposes customer lookup endpoints that downstream services (such as order aggregation) can reuse.
* **Order Lifecycle:** The `order-service` supports creating, listing, and retrieving orders and emits events for payment and refund workflows.
* **Asynchronous Payment Processing:** The `payment-service` consumes order events, simulates payment outcomes, and publishes follow-up events for success or failure scenarios.
* **Inventory Reservation:** The `inventory-service` listens for payment confirmations to reserve stock or trigger compensating rollbacks when payments fail.
* **Refund Handling:** The `refund-service` reacts to refund requests and drives the compensation side of the saga by emitting `payment-refunded` events.
* **Job Management:** The `job-service` provides paginated job listings and creation APIs for operational back-office use cases.
* **API Gateway & Security:** The `gateway-service` centralizes traffic, performs JWT validation, and routes authorized requests to internal services.
* **Service Discovery:** The `discovery-service` (Eureka) supplies dynamic service registration and lookup to keep communication decoupled.
* **Order Aggregation:** The `aggregator-service` composes order and customer data into management-friendly views under `/aggregation` endpoints.

### Observability

Every service exposes Prometheus metrics at `/actuator/prometheus` and
includes the Micrometer Prometheus registry. The provided
`docker-compose.yaml` starts Prometheus and Grafana along with the
services. Prometheus is configured to scrape each service and Grafana can
be used to build dashboards for monitoring.

To launch the stack:

```bash
docker-compose up --build
```

Prometheus will be available at http://localhost:9090 and Grafana at
http://localhost:3000. Grafana is automatically configured with a
Prometheus datasource, so you can start building dashboards without
any manual setup.
