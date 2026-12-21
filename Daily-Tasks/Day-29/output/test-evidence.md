# Day 29 – Endpoint Test Evidence

Base URL: `http://localhost:8080`

| Test | Request | Authentication | Expected status |
|---|---|---|---|
| 1 | GET /api/health | None | 200 |
| 2 | GET /api/account | None | 401 |
| 3 | GET /api/account | Basic demo / Demo@123 | 200 |

Public response example:
```json
{"status":"UP"}
```

Authenticated response example:
```json
{"message":"Authenticated account endpoint"}
```

Postman: choose Basic Auth for the account request and enter the local demo credentials. The examples are reference responses, not screenshots from an executed run.
