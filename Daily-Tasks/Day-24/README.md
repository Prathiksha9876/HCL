# Day 24 – Student DTO and Validation

## Objective
Create a Student DTO and a POST endpoint with request validation.

## Concepts
- DTO transfers request data between the client and API.
- @NotBlank validates required text.
- @Email validates email format.
- @NotNull and @Min validate age.
- @Valid triggers validation of the request body.

## Run
```bash
mvn spring-boot:run
```

## Endpoint
POST http://localhost:8080/api/students

Request:
```json
{"name":"Rahul Sharma","email":"rahul@example.com","age":21}
```

Successful response: HTTP 201 Created with generated student ID and submitted details. Invalid fields return HTTP 400 Bad Request.

## Implementation
StudentRequest contains validation annotations. StudentController accepts the DTO using @RequestBody and @Valid and returns StudentResponse.

Note: this endpoint uses an in-memory ID sequence; data is not persisted.