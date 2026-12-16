# Day 25 – Service Layer and Constructor Injection

## Objective
Move business logic into StudentService and inject it into StudentController through its constructor.

## Request flow
Client → StudentController → StudentService → StudentResponse

## Concepts
- @Service registers the service as a Spring bean.
- Constructor injection provides the controller's required dependency.
- The controller handles HTTP requests while the service handles the application operation.
- @Valid validates the request DTO.

## Run
```bash
mvn spring-boot:run
```

## Endpoint
POST http://localhost:8080/api/students

Request:
```json
{"name":"Priya Kumar","email":"priya@example.com","age":22}
```

Expected status: HTTP 201 Created. The response contains the generated ID and student details.

## Implementation
StudentController receives StudentService through its constructor and calls studentService.create(request).