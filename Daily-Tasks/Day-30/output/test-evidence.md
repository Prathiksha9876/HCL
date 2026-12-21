# Day 30 – Role Authorization Test Evidence

Base URL: `http://localhost:8080`

| Endpoint | ADMIN | STUDENT |
|---|---:|---:|
| GET /api/health | 200 | 200 |
| GET /api/admin/reports | 200 | 403 |
| GET /api/student/profile | 403 | 200 |

## Postman
For each request select Authorization → Basic Auth.
- ADMIN account: `admin / Admin@123`
- STUDENT account: `student / Student@123`

## Meaning of status codes
- 200 OK: authentication and role authorization succeeded.
- 401 Unauthorized: credentials are missing or invalid.
- 403 Forbidden: user is authenticated but does not have the required role.

The status matrix is the test plan; run locally and capture actual Postman screenshots if evidence images are required.
