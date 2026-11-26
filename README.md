

\# Customer \& Orders Microservices



A Spring Boot microservices project demonstrating communication between two independent services using \*\*Spring RestClient\*\*.



\*\*Student Name:\*\* Omer Abubeker  

\*\*Student ID:\*\* UGR/6702/16



\## 1. Project Overview



This project consists of two independent Spring Boot microservices:



| Service | Port | Database | Responsibility |

|---|---:|---|---|

| Customer Service | 8081 | H2 (In-Memory) | Manages customer information and retrieves customer orders |

| Orders Service | 8082 | MySQL (`orders\_db`) | Manages orders and validates customers |



Each service has its own database and communicates with the other through REST APIs.



\## 2. Technologies Used



\- Java

\- Spring Boot

\- Spring Web

\- Spring Data JPA

\- Spring RestClient

\- H2 Database

\- MySQL

\- Maven

\- REST APIs



\## 3. Sample Customer Data



The Customer Service uses the following sample customer records:



| ID | Email | Name |

|---:|---|---|

| 1 | omer@gmail.com | Omer Abubeker |

| 2 | umizumi@gmail.com | umi zumi |



\## 4. Microservices Communication



The two services communicate using Spring `RestClient`.



\### A. Customer Service to Orders Service



Customer Service retrieves a customer's orders by communicating with Orders Service.



\*\*Customer endpoint:\*\*



`GET /api/customers/{id}/orders`



\*\*Orders endpoint called internally:\*\*



`GET /api/orders/customer/{id}`



\### B. Orders Service to Customer Service



Orders Service checks whether a customer exists before creating or updating an order.



\*\*Customer endpoint called internally:\*\*



`GET /api/customers/{id}`



\## 5. Project Structure



```text

microservices/

│

├── customer/

│   └── src/

│       └── main/

│           └── java/

│

├── orders/

│   └── src/

│       └── main/

│           └── java/

│

├── mvnw

├── mvnw.cmd

└── README.md

```



\## 6. How to Run the Project



\### Prerequisites



\- Java JDK

\- MySQL Server

\- Maven



\### Step 1: Start MySQL



Make sure your MySQL server is running and the `orders\_db` database is available.



The database password is read from the `DB\_PASSWORD` environment variable. If it is not set, the application uses `root` as the default password.



\### Step 2: Run Customer Service



Open a terminal in the main project directory and execute:



```powershell

.\\mvnw.cmd -pl customer spring-boot:run

```



Customer Service runs on port `8081`.



\### Step 3: Run Orders Service



Open another terminal and execute:



```powershell

.\\mvnw.cmd -pl orders spring-boot:run

```



Orders Service runs on port `8082`.



\### H2 Database Console



Customer Service uses an in-memory H2 database.



\- URL: http://localhost:8081/h2-console

\- JDBC URL: `jdbc:h2:mem:customerdb`

\- Username: `sa`

\- Password: Leave empty



\*\*Note:\*\* H2 is an in-memory database. Customer records are cleared when Customer Service shuts down.



\## 7. API Endpoints



\### Customer Service — Port 8081



Base URL: `http://localhost:8081/api/customers`



| HTTP Method | Endpoint | Description |

|---|---|---|

| GET | `/api/customers` | Retrieve all customers |

| GET | `/api/customers/{id}` | Retrieve a customer by ID |

| POST | `/api/customers` | Create a customer |

| PUT | `/api/customers/{id}` | Update a customer |

| DELETE | `/api/customers/{id}` | Delete a customer |

| GET | `/api/customers/{id}/orders` | Retrieve a customer's orders |



\### Orders Service — Port 8082



Base URL: `http://localhost:8082/api/orders`



| HTTP Method | Endpoint | Description |

|---|---|---|

| GET | `/api/orders` | Retrieve all orders |

| GET | `/api/orders/{id}` | Retrieve an order by ID |

| GET | `/api/orders/customer/{customerId}` | Retrieve orders by customer ID |

| POST | `/api/orders` | Create an order |

| PUT | `/api/orders/{id}` | Update an order |

| DELETE | `/api/orders/{id}` | Delete an order |



\## 8. Testing the APIs



The following examples demonstrate communication between the two services.



\### Create a Customer



```bash

curl -X POST http://localhost:8081/api/customers \\

&#x20; -H "Content-Type: application/json" \\

&#x20; -d '{"name":"Omer Abubeker","email":"omer@gmail.com"}'

```



\### Create an Order



```bash

curl -X POST http://localhost:8082/api/orders \\

&#x20; -H "Content-Type: application/json" \\

&#x20; -d '{"product":"Laptop","quantity":1,"price":1200.0,"customerId":1}'

```



Orders Service contacts Customer Service to validate that customer ID `1` exists.



\### Retrieve a Customer's Orders



```bash

curl http://localhost:8081/api/customers/1/orders

```



Customer Service communicates with Orders Service using `RestClient` to retrieve the customer's orders.



\## 9. Key Learning Outcomes



Through this project, I practiced:



\- Building independent Spring Boot microservices.

\- Developing RESTful CRUD APIs.

\- Connecting applications to different databases.

\- Using Spring Data JPA for database operations.

\- Implementing service-to-service communication using `RestClient`.

\- Validating customer information across microservices.

\- Retrieving related data from multiple microservices.



\---



\*\*Project:\*\* Customer \& Orders Microservices  

\*\*Architecture:\*\* Two Independent Spring Boot Services  

\*\*Communication:\*\* REST API using Spring RestClient  

\*\*Student:\*\* Omer Abubeker



