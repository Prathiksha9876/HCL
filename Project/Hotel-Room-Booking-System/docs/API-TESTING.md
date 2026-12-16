# API testing sequence

Base URL: `http://localhost:8080/api/v1`

## 1. Guest
`POST /guests`
```json
{"firstName":"Rahul","lastName":"Sharma","email":"rahul.test@example.com","phoneNumber":"9876543210","address":"Chennai, Tamil Nadu"}
```
Use the returned `id` as `guestId`.

## 2. Inventory
`POST /room-types`
```json
{"name":"Deluxe","description":"Deluxe double room","maxOccupancy":3,"bedType":"Queen"}
```
`POST /rooms`
```json
{"roomNumber":"101","roomTypeId":1,"floor":1,"status":"AVAILABLE","description":"First floor"}
```
`POST /rate-plans`
```json
{"name":"Standard Flexible","roomTypeId":1,"basePrice":3500.00,"currency":"INR","startDate":"2027-01-01","endDate":"2027-12-31"}
```
Replace IDs with the IDs returned by your API.

## 3. Availability and booking
`GET /reservations/availability?checkIn=2027-01-10&checkOut=2027-01-12&adults=2&children=0`

`POST /reservations`
```json
{"guestId":1,"roomTypeId":1,"ratePlanId":1,"checkInDate":"2027-01-10","checkOutDate":"2027-01-12","adults":2,"children":0}
```
Then confirm:
`POST /reservations/{reservationId}/confirm`

## 4. Front desk
`POST /front-desk/reservations/{reservationId}/check-in?roomId=1`

`POST /front-desk/reservations/{reservationId}/charges`
```json
{"description":"Restaurant","amount":850.00}
```
`GET /front-desk/reservations/{reservationId}/folio`

`POST /front-desk/reservations/{reservationId}/check-out`

## 5. Reports
`GET /reports/occupancy?date=2027-01-10`
`GET /reports/adr?from=2027-01-01&to=2027-01-31`

## Existing CRUD endpoints
- Guests: `GET /guests`, `GET /guests/{id}`, `PUT /guests/{id}`, `DELETE /guests/{id}`
- Room types: `GET /room-types`, `GET /room-types/{id}`, `PUT /room-types/{id}`, `DELETE /room-types/{id}`
- Rooms: `GET /rooms`, `GET /rooms/{id}`, `PUT /rooms/{id}`, `DELETE /rooms/{id}`
- Rate plans: `GET /rate-plans`, `GET /rate-plans/room-type/{roomTypeId}`, `GET /rate-plans/{id}`, `PUT /rate-plans/{id}`, `DELETE /rate-plans/{id}`
