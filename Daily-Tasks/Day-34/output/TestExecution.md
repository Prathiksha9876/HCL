# Day 34 – Test Execution

## Test command
```bash
mvn test
```

## Test checks
- Sends a mock GET request to `/api/greeting`.
- Verifies that the endpoint returns HTTP 200 OK.
- Verifies the response body is `Hello from MockMvc test`.

## What this test covers
The test checks the controller's request mapping and returned response through Spring MVC. It does not test database access or a real network server.
