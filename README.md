# Computer Shop - Customer & Orders Microservices
Author: Omer Abubeker | ID: UGR/6702/16

| Service | Port | DB |
|---|---|---|
| customer-service | 8081 | H2 (in-memory, console: /h2-console) |
| orders-service | 8082 | MySQL (`ordersdb`, user root / pass root — edit application.properties) |

Run: start MySQL, then `mvn spring-boot:run` in each folder (Java 17+).

## Test
```
curl -X POST localhost:8081/api/customers -H "Content-Type: application/json" -d '{"name":"Omer","email":"omer@example.com","phone":"0911","address":"Addis Ababa"}'
curl -X POST localhost:8082/api/orders -H "Content-Type: application/json" -d '{"customerId":1,"brand":"HP","model":"ProBook 450","category":"LAPTOP","specs":"16GB RAM, 512GB SSD","quantity":1,"price":1200}'
curl localhost:8081/api/customers/1/orders
```
