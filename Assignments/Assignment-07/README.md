# Assignment 07 – JWT Authentication and Role-Based Authorization

## Overview
A Spring Boot REST API demonstrating stateless JWT authentication and authorization for two roles: `ADMIN` and `STUDENT`.

## Features
- Public health endpoint and public login endpoint.
- JWT bearer-token authentication.
- Role-based access: ADMIN and STUDENT.
- Token signature and expiry validation.
- Security flow diagram, Postman collection, sample test evidence, and security review checklist.
- Demo users are in-memory test accounts. No real credentials or production secrets are included.

## Technology
- Java 17
- Spring Boot 3.3.5
- Spring Security 6
- JJWT 0.12.6
- Maven

## Project structure
```
Assignment-07/
├── README.md
├── code/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/hcl/securitydemo/
│       │   ├── SecurityDemoApplication.java
│       │   ├── config/SecurityConfig.java
│       │   ├── controller/AuthController.java
│       │   ├── controller/DemoController.java
│       │   ├── security/JwtAuthenticationFilter.java
│       │   └── security/JwtService.java
│       └── resources/application.properties
└── output/
    ├── security-flow.md
    ├── endpoint-test-evidence.md
    └── security-review-checklist.md
```

## Run locally
1. Install JDK 17+ and Maven.
2. Open a terminal in `code/`.
3. Set a local signing key. Use a random Base64-encoded key of at least 32 bytes; never commit a real key.
   - PowerShell: `$env:JWT_SECRET = [Convert]::ToBase64String((1..32 | ForEach-Object { Get-Random -Maximum 256 }))`
   - Linux/macOS: `export JWT_SECRET="$(openssl rand -base64 32)"`
4. Run: `mvn spring-boot:run`
5. Import `../output/postman_collection.json` into Postman.

## Test-only accounts
| Username | Password | Role |
|---|---|---|
| admin | Admin@123 | ADMIN |
| student | Student@123 | STUDENT |

These are demo-only credentials for local practice. Replace them with securely provisioned identities before any real deployment.

## Endpoints
| Method | Endpoint | Access |
|---|---|---|
| GET | `/api/public/health` | Public |
| POST | `/api/auth/login` | Public |
| GET | `/api/admin/dashboard` | ADMIN |
| GET | `/api/student/profile` | STUDENT |

### Login request
```http
POST /api/auth/login
Content-Type: application/json

{"username":"admin","password":"Admin@123"}
```
A successful response contains a signed access token and its expiry duration. Use it in the Authorization header:
`Authorization: Bearer <access-token>`

### Authorization behavior
- No token or an invalid/expired token on a protected route: HTTP 401.
- A valid token with the wrong role: HTTP 403.
- A valid ADMIN token can access the admin route; a valid STUDENT token can access the student route.

## Token security explanation
- **Expiry:** The access token has a short lifetime (15 minutes). After expiry, the client must authenticate again in this demo. The server rejects expired tokens.
- **Signature validation:** The server verifies the JWS signature using the configured secret key before trusting claims. A modified token fails verification.
- **Refresh-token risks:** Refresh tokens are long-lived credentials. Theft can let an attacker obtain new access tokens. If refresh tokens are added, use rotation, reuse detection, revocation, secure HttpOnly/SameSite cookies where appropriate, CSRF protection for cookie-based flows, and server-side storage of hashed token identifiers. This demo intentionally does not issue refresh tokens.

## Security flow diagram
See [output/security-flow.md](output/security-flow.md).

## Endpoint test evidence
See [output/endpoint-test-evidence.md](output/endpoint-test-evidence.md). The file contains reproducible test cases and representative response shapes; run the collection locally to capture actual screenshots for your environment.

## Security review checklist
See [output/security-review-checklist.md](output/security-review-checklist.md).

## Important implementation notes
- Passwords are stored as BCrypt hashes in the in-memory demo user store.
- The API is stateless; the server does not use an HTTP session for authentication.
- The signing key is supplied through an environment variable, not source control.
- CORS, HTTPS termination, persistent user storage, audit logging, rate limiting, and production secret management must be configured for a real deployment.
