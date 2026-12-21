# Day 30 – Role-Based Authorization

## Task
Create two roles and restrict an endpoint to one role.

## Roles and access
- ADMIN can access `GET /api/admin/reports`.
- STUDENT can access `GET /api/student/profile`.
- Both roles can access `GET /api/health`.
- A valid user with the wrong role receives 403 Forbidden.

## Run
From `code/`, run `mvn spring-boot:run`.

## Test-only accounts
- `admin / Admin@123`
- `student / Student@123`

## Evidence
See [output/test-evidence.md](output/test-evidence.md) for the access matrix and Postman steps.
