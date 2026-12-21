# Day 29 – Public and Authenticated Endpoints

## Task
Configure one public health endpoint and one authenticated endpoint.

## Implementation
A Spring Boot REST API uses Spring Security HTTP Basic authentication for this foundational exercise. The health endpoint is public; the account endpoint requires a valid authenticated user.

## Run
From the `code/` folder run `mvn spring-boot:run`. The server starts on port 8080.

## Endpoints
- `GET /api/health` – public, no credentials required.
- `GET /api/account` – authenticated, use HTTP Basic credentials.

Demo-only account: `demo / Demo@123`.

## Test
See [output/test-evidence.md](output/test-evidence.md). These are reproducible request cases and representative responses; execute them locally to capture actual screenshots.
