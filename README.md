## Task Management API (ToDo)

A RESTful API for managing task lists, built with **Java 17** and **Spring Boot 4**. This project demonstrates clean architecture, data validation, centralized error handling, and containerization.

## Technology Stack
* **Java 17**
* **Spring Boot 4.x** (Data JPA, Web, Validation)
* **PostgreSQL** (Relational Database)
* **Liquibase** (Database Migrations)
* **Swagger** (API Documentation)
* **Docker & Docker Compose** (Containerization)
* **Maven** (Build Tool)

## Starting

### 1. Using Docker (Recommended)
You don't need to install Java or PostgreSQL locally. You only need Docker installed.

1. Clone the repository.
2. Run the following command in the project root:
   ```bash
   docker-compose up --build
3. The API will be accessible at: http://localhost:8081/

### 2. Local Development
Ensure you have a PostgreSQL instance running.

Update the connection settings in **src/main/resources/application.properties** (or application.yaml).

Run the application via your IDE or using Maven:
   ```bash
   mvn spring-boot:run
   ```
### 3. API Documentation
Once the application is running, the interactive Swagger UI is available at:
👉 http://localhost:8081/swagger-ui/index.html/

### 4. Endpoints
There are some basic ways to interact with API and data:

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| **GET** | `/api/v1/tasks` | Retrieve all tasks |
| **GET** | `/api/v1/tasks/{id}` | Get a single task by ID |
| **POST** | `/api/v1/tasks` | Create a new task |
| **PUT** | `/api/v1/tasks/{id}` | Update an existing task |
| **DELETE** | `/api/v1/tasks/{id}` | Remove a task |

### 5. Key Features & Architecture
* **Layered Architecture:** Clear separation between Controllers, Services, Repositories, and Mappers.
* **DTO Pattern:** Uses Java Records (`TaskRequest`, `TaskResponse`) for secure data transfer.
* **Global Exception Handling:** Unified JSON error responses for 404, 400, and 500 status codes.
* **Database Migrations:** Liquibase ensures consistent database schema across different environments.
* **Input Validation:** Enforces rules like non-empty titles and mandatory status fields using Jakarta Validation (Hibernate Validator).
* **Multi-stage Docker Build:** Optimized Dockerfile for small and secure production images.

### 6. Testing
To run the unit and integration tests, use:
```bash
mvn test
```
#### Code Coverage (JaCoCo)
The project uses JaCoCo (Java Code Coverage Library) to measure and report how much of the source code is executed by the unit tests.

How to generate the report:
To run all tests and generate a fresh coverage report, execute the following command in your terminal:

```bash
mvn clean verify
```
Where to find the results:
Once the build is successful, you can find the detailed HTML report at:
*target/site/jacoco/index.html*