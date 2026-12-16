# Day 26 – Global Exception Handling

## Objective
Handle a student-not-found condition centrally and return HTTP 404.

## Concepts
- StudentNotFoundException is a custom runtime exception.
- @RestControllerAdvice applies exception handling across controllers.
- @ExceptionHandler maps a specific exception to a response.
- ResponseEntity sets the HTTP status and response body.

## Run
```bash
mvn spring-boot:run
```

## Endpoints
POST http://localhost:8080/api/students
GET http://localhost:8080/api/students/{id}

Create a student first, then retrieve its ID. An unknown ID such as 999 returns HTTP 404 Not Found with a JSON error body containing timestamp, status, error, and message.

## Implementation
StudentService stores records in a concurrent in-memory map and throws StudentNotFoundException when an ID is absent. GlobalExceptionHandler converts that exception into a consistent 404 response.

Note: records are cleared when the application restarts.