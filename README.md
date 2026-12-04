# \# Computer Shop – Microservices with AI Integration

# 

# \*\*Author:\*\* Omer Abubeker  

# \*\*Student ID:\*\* UGR/6702/16

# 

# A Spring Boot microservices application for managing computer shop customers and orders. The system uses centralized configuration, service discovery, API Gateway routing, and an AI-powered question-answering service integrated with Ollama.

# 

# \## 1. Project Architecture

# 

# | Service | Port | Description |

# |---|---:|---|

# | Config Server | 8888 | Centralized configuration from a Git repository |

# | Eureka Server | 8761 | Service registration and discovery |

# | API Gateway | 8080 | Single entry point for client requests |

# | Customer Service | 8081 | Customer management using H2 |

# | Orders Service | 8082 | Order management using MySQL |

# | AI Q\&A Service | 8083 | Answers questions using shop data and Ollama |

# 

# \## 2. Technologies Used

# 

# \- Java 17+

# \- Spring Boot

# \- Spring Cloud Config

# \- Netflix Eureka

# \- Spring Cloud Gateway

# \- Spring Data JPA

# \- H2 Database

# \- MySQL

# \- Ollama (Qwen 2.5 0.5B, if configured)

# \- Maven

# \- Git and GitHub

# 

# \## 3. Database Configuration

# 

# | Service | Database | Details |

# |---|---|---|

# | Customer Service | H2 | In-memory database |

# | Orders Service | MySQL | Database: `ordersdb` |

# 

# Update database credentials using your local environment configuration. Do not commit passwords or other secrets to GitHub.

# 

# \## 4. Running the Application

# 

# \### Prerequisites

# 

# \- Java 17 or higher

# \- Maven

# \- MySQL Server

# \- Ollama installed

# \- Config repository accessible to Config Server

# 

# \### Start the Services

# 

# Start the services in this order:

# 

# 1\. Config Server

# 2\. Eureka Server

# 3\. Customer Service

# 4\. Orders Service

# 5\. AI Q\&A Service

# 6\. API Gateway

# 

# Run each service from its own project folder:

# 

# ```bash

# mvn spring-boot:run

# ```

# 

# Start MySQL before running Orders Service.

# 

# Start Ollama and ensure the configured model is available. For example, if using Qwen 2.5 0.5B:

# 

# ```bash

# ollama run qwen2.5:0.5b

# ```

# 

# \## 5. Service Dashboards and Endpoints

# 

# | Component | URL |

# |---|---|

# | Eureka Dashboard | http://localhost:8761 |

# | Config Server | http://localhost:8888 |

# | API Gateway | http://localhost:8080 |

# | H2 Console | http://localhost:8081/h2-console |

# | Ollama API | http://localhost:11434 |

# 

# \## 6. API Testing

# 

# Use Thunder Client, curl, or another REST client.

# 

# \### Create a Customer

# 

# ```bash

# curl -X POST http://localhost:8080/api/customers \\

# \-H "Content-Type: application/json" \\

# \-d '{"name":"Omer","email":"omer@example.com","phone":"0911","address":"Addis Ababa"}'

# ```

# 

# \### Create an Order

# 

# ```bash

# curl -X POST http://localhost:8080/api/orders \\

# \-H "Content-Type: application/json" \\

# \-d '{"customerId":1,"brand":"HP","model":"ProBook 450","category":"LAPTOP","specs":"16GB RAM, 512GB SSD","quantity":1,"price":1200}'

# ```

# 

# \### Get a Customer's Orders

# 

# ```bash

# curl http://localhost:8080/api/customers/1/orders

# ```

# 

# \### Get All Customers

# 

# ```bash

# curl http://localhost:8080/api/customers

# ```

# 

# \### Get All Orders

# 

# ```bash

# curl http://localhost:8080/api/orders

# ```

# 

# \## 7. AI Question Answering

# 

# The AI Q\&A Service uses shop customer and order information to answer questions. It retrieves relevant data from the microservices and uses Ollama to generate natural-language responses.

# 

# Example questions:

# 

# \- How many orders does customer 1 have?

# \- What products did customer 1 order?

# \- Who ordered the HP ProBook 450?

# \- What is customer 1's total spending?

# 

# Example request:

# 

# ```bash

# curl -X POST http://localhost:8080/api/ai/ask \\

# \-H "Content-Type: application/json" \\

# \-d '{"question":"How many orders does customer 1 have and what did they order?"}'

# ```

# 

# The AI service can use a template-based fallback if Ollama is unavailable.

# 

# \## 8. Main Features

# 

# \- Centralized configuration using Spring Cloud Config.

# \- Automatic service registration and discovery using Eureka.

# \- API Gateway for routing requests.

# \- Customer and order management through separate microservices.

# \- Communication between services.

# \- MySQL and H2 database integration.

# \- AI-powered question answering using shop data and Ollama.

# \- Fallback responses when the Ollama service is unavailable.

# 

# \## 9. Project Structure

# 

# ```text

# computer-shop-microservices/

# ├── config-repo/

# ├── config-server/

# ├── eureka-server/

# ├── customer-service/

# ├── orders-service/

# ├── api-gateway/

# ├── ai-qa-service/

# └── README.md

# ```

# 

# \## 10. Author

# 

# \*\*Omer Abubeker\*\*  

# \*\*Student ID:\*\* UGR/6702/16  

# \*\*Project:\*\* Computer Shop Microservices – Lab 8



