# Lab 9: Spring Boot Actuators and Admin Server

OrderService (REST API with Spring Data JPA and H2) monitored with Spring Boot Actuator and a Spring Boot Admin Server dashboard.

## Run
1. Run admin-server (port 8888): http://localhost:8888
2. Run OrderService (port 8081)

## Features
- CRUD REST API: /api/orders
- Actuator endpoints: /actuator/health, /info, /metrics, /beans
- Spring Boot Admin dashboard with health, metrics, loggers and HTTP traces
