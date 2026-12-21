# Endpoint Test Evidence

Base URL: `http://localhost:8080`

The examples below are representative response shapes for local tests. Run the requests using the Postman collection in this folder and save screenshots from your own run if screenshots are required by the trainer.

## Test accounts
- ADMIN: `admin / Admin@123`
- STUDENT: `student / Student@123`

## Test cases

| # | Request | Credentials/token | Expected result |
|---|---|---|---|
| 1 | GET /api/public/health | None | 200 OK |
| 2 | POST /api/auth/login | ADMIN test account | 200 OK + access token |
| 3 | POST /api/auth/login | STUDENT test account | 200 OK + access token |
| 4 | GET /api/admin/dashboard | ADMIN token | 200 OK |
| 5 | GET /api/admin/dashboard | STUDENT token | 403 Forbidden |
| 6 | GET /api/student/profile | STUDENT token | 200 OK |
| 7 | GET /api/student/profile | ADMIN token | 403 Forbidden |
| 8 | GET /api/admin/dashboard | No token | 401 Unauthorized |
| 9 | GET /api/student/profile | Expired/altered token | 401 Unauthorized |

## Representative response bodies

Health:
```json
{"status":"UP","access":"public"}
```

Admin route with ADMIN token:
```json
{"message":"Welcome to the ADMIN dashboard"}
```

Student route with STUDENT token:
```json
{"message":"Welcome to the STUDENT profile"}
```

A successful login returns:
```json
{
  "accessToken": "<signed-jwt>",
  "tokenType": "Bearer",
  "expiresIn": 900
}
```

## How to test in Postman
1. Send GET `/api/public/health`; confirm 200.
2. Send POST `/api/auth/login` with JSON body and copy `accessToken`.
3. Open Authorization → Bearer Token and paste the token.
4. Call the ADMIN and STUDENT endpoints with each role's token.
5. Remove the token to verify 401. Use a token from the other role to verify 403.
6. Alter one character in a token or wait until expiry to verify rejection.

## Evidence status
This repository includes the runnable source, Postman request collection, and test matrix. The response bodies above are examples, not screenshots or claims of a completed local Postman execution.
