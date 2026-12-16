# Hotel Room Booking & Front-Desk System

Spring Boot REST API backend for the HCL JFS-05 capstone project.

## Technology
- Java 21, Spring Boot 4.2.0, Spring Data JPA, Hibernate
- MySQL 8
- Maven
- Postman

## Run locally
1. Create the database:
   ```sql
   CREATE DATABASE hotel_booking_db;
   ```
2. Set your local database password in `src/main/resources/application.properties`. Do not commit real credentials.
3. From this folder run:
   ```powershell
   .\mvnw.cmd clean test
   .\mvnw.cmd spring-boot:run
   ```
4. API base URL: `http://localhost:8080/api/v1`

Hibernate `ddl-auto=update` creates/updates the tables. For a final deployment, use Flyway/Liquibase migrations and environment variables for credentials.

## Implemented API areas
| Area | Base path | Features |
|---|---|---|
| Guests | `/guests` | CRUD |
| Room types | `/room-types` | CRUD, soft deactivation |
| Rooms | `/rooms` | CRUD, soft deactivation |
| Rate plans | `/rate-plans` | CRUD, room-type lookup |
| Reservations | `/reservations` | Availability search, booking hold, confirm, cancel, lookup |
| Front desk | `/front-desk` | Check-in, check-out, folio charges, folio view |
| Reports | `/reports` | Occupancy and ADR |

## Reservation flow
1. Create a guest.
2. Create room types, rooms, and a rate plan.
3. Search: `GET /reservations/availability?checkIn=2027-01-10&checkOut=2027-01-12&adults=2&children=0`
4. Create a reservation. It starts as `PENDING_PAYMENT` and holds inventory for 15 minutes.
5. Call `POST /reservations/{id}/confirm` to simulate successful payment and confirm the booking.
6. Front desk checks in by providing a room ID.
7. Add folio charges while checked in.
8. Check out to receive an invoice with 5% tax.

## Important implementation notes
- The confirmation endpoint is a **payment simulation**; no payment gateway is integrated.
- Security is currently configured to permit all requests for local development. Authentication, JWT/session handling, and role-based authorization are not yet production-ready and must be implemented before deployment/evaluation if required by the rubric.
- Automated integration testing against a live MySQL instance is still required. The project archive should be compiled and run on the target Windows machine before treating the implementation as verified.
- Tax is currently set to 5% in `FrontDeskServiceImpl`; adjust it to the tax rule specified by your project evaluator/business requirements.
- Reservation pricing currently uses `ratePlan.basePrice × number of nights`; additional fees/discounts are not included.
