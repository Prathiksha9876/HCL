# Day 34 – MockMvc Test for a REST Endpoint

## Objective
I added a MockMvc test to check a REST endpoint without starting the full application server.

## What I implemented
- Created a small Spring Boot REST controller.
- Exposed the `GET /api/greeting` endpoint.
- Wrote a JUnit 5 test using `@WebMvcTest` and `MockMvc`.
- Checked the HTTP status and response body.

## Run the test
Open the `code` folder in VS Code or IntelliJ and run:

```bash
mvn test
```

## Key learning
MockMvc sends a mock HTTP request to the Spring MVC layer. It helps test controller mappings, status codes, and response content without launching a real web server.
