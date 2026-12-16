# Assignment 6 – Spring Core, Spring Boot, and REST

## Assignment Questions and Implementation

### Question 1: Develop a Spring Boot REST service for managing student records.
Implemented a Spring Boot application that exposes REST endpoints to create, retrieve, update, and delete student records. Spring Data JPA persists records in an H2 in-memory database.

### Question 2: Separate controller, service, repository, entity, and DTO responsibilities.
The application follows layered architecture:
- **Controller:** receives HTTP requests and returns API responses.
- **Service:** contains student-management business logic.
- **Repository:** performs database operations through Spring Data JPA.
- **Entity:** maps the Student class to the students table.
- **DTO:** separates incoming request data and outgoing response data from the persistence entity.

### Question 3: Implement GET, POST, PUT, PATCH, and DELETE operations where appropriate.
| Method | Endpoint | Purpose | Success status |
|---|---|---|---|
| POST | /api/students | Create a student | 201 Created |
| GET | /api/students | Retrieve all students | 200 OK |
| GET | /api/students/{id} | Retrieve one student | 200 OK |
| PUT | /api/students/{id} | Replace all student fields | 200 OK |
| PATCH | /api/students/{id} | Update supplied fields only | 200 OK |
| DELETE | /api/students/{id} | Delete a student | 204 No Content |

### Question 4: Validate incoming data using Bean Validation and @Valid.
StudentRequest validates name, email, and age. StudentPatchRequest validates optional fields when supplied. The controller uses @Valid on request bodies. Invalid requests return HTTP 400 with field-level error details.

### Question 5: Implement centralized error handling using @ControllerAdvice.
GlobalExceptionHandler uses @RestControllerAdvice (the REST response form of @ControllerAdvice) to handle missing students, duplicate email addresses, validation failures, and database constraint violations with consistent JSON responses.

### Question 6: Document the API endpoints and request/response formats using OpenAPI.
springdoc-openapi generates the OpenAPI specification and Swagger UI. The controller uses @Tag and @Operation annotations.

## Technology
- Java 21
- Spring Boot 3.4.5
- Spring Web
- Spring Data JPA
- Bean Validation
- H2 Database
- Springdoc OpenAPI 2.8.6
- Maven

## Project Structure
```text
code/
└── src/main/
    ├── java/com/hcl/student/
    │   ├── controller/
    │   ├── dto/
    │   ├── entity/
    │   ├── exception/
    │   ├── repository/
    │   ├── service/
    │   └── StudentManagementApplication.java
    └── resources/application.properties
```

## Run the Application
Open a terminal in the `code` directory and run:

```bash
mvn spring-boot:run
```

Base URL: http://localhost:8080

Swagger UI: http://localhost:8080/swagger-ui/index.html

OpenAPI JSON: http://localhost:8080/v3/api-docs

H2 Console: http://localhost:8080/h2-console

JDBC URL for H2 Console: `jdbc:h2:mem:studentdb`

## Request Format

POST /api/students

```json
{
  "name": "Ananya Sharma",
  "email": "ananya@example.com",
  "age": 21
}
```

## PATCH Request Format

PATCH /api/students/1

```json
{
  "age": 22
}
```

Only fields supplied in the PATCH body are changed.

## Error Response

A missing student returns HTTP 404 with a JSON body containing timestamp, status, error, and message. Validation failures return HTTP 400 with fieldErrors. Duplicate email addresses return HTTP 409 Conflict.

## Notes
The H2 database is in-memory. Student records are available while the application is running and are cleared when it stops.
