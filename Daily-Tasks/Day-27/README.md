# Day 27 – OpenAPI Documentation with Swagger UI

## Objective
Document the Student REST API with OpenAPI annotations and provide interactive Swagger UI.

## Dependency
The project uses springdoc-openapi-starter-webmvc-ui version 2.8.9.

## Annotations
- @Tag groups related endpoints.
- @Operation describes an endpoint.
- @ApiResponse documents HTTP responses.
- @Schema describes API model information.

## Run
```bash
mvn spring-boot:run
```

## Documentation URLs
Swagger UI: http://localhost:8080/swagger-ui/index.html
OpenAPI JSON: http://localhost:8080/v3/api-docs

## Documented endpoints
| Method | URL | Purpose |
|---|---|---|
| POST | /api/students | Register a student |
| GET | /api/students/{id} | Retrieve a student by ID |

Use Swagger UI's Try it out feature to submit a valid student request, then retrieve the returned ID.

The API includes validation and the global 404 exception handler from the previous day's implementation.