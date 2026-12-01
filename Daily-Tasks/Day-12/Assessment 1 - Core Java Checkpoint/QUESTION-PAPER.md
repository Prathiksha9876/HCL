# Assessment 1 — Core Java Checkpoint
## Practical Question Paper

**Duration:** 3 hours  
**Total:** 100 marks  
**Project:** JFS-05 — Hotel Room Booking & Front-Desk System  
**Technology restriction:** Plain Java 21 + Maven. No Spring, no database. Store data in memory.

## Problem statement
Build a menu-driven console application for a small hotel. The application must implement the following two end-to-end business flows.

### Flow 1 — Search rooms and create a reservation
1. Maintain a room inventory with room number, room type, capacity and status.
2. Allow a guest to enter check-in date, check-out date and guest count.
3. Reject invalid date ranges (check-out must be after check-in) and invalid guest counts.
4. Search for rooms that can accommodate the guest count and are available for the requested date range.
5. Calculate the stay price using `BigDecimal`; do not use `double` or `float` for money.
6. Create a reservation with a unique confirmation number and a hold status.
7. Prevent overlapping reservations for the same room.
8. Provide a way to list reservations in a predictable sorted order.

### Flow 2 — Front-desk check-in, charges and checkout
1. Find a reservation using its confirmation number.
2. Check in a guest only when the reservation is valid and the room is eligible.
3. Assign the room and update its status.
4. Allow the front desk to post add-on charges such as food or laundry to the guest folio.
5. On checkout, calculate room charges plus add-on charges and tax using `BigDecimal`.
6. Display an itemised invoice and mark the reservation/room with the correct final status.
7. Reject duplicate checkout and invalid charge operations with meaningful errors.

## Required OOP and language concepts
Your solution must include all of the following:
1. At least one abstract class or meaningful interface hierarchy.
2. At least one interface with two meaningful implementations, or an equivalent role/strategy abstraction.
3. Correct method overriding and at least one overloaded method.
4. Private fields, constructors and appropriate access modifiers.
5. One custom **checked** exception (for example, `ReservationNotFoundException`).
6. One custom **unchecked** exception (for example, `InvalidBookingException`).
7. Use `List`, `Set`, `Map` and `Queue` in appropriate roles; explain the choice in comments.
8. Use `Comparable` or a `Comparator` to sort rooms or reservations.
9. Include a generic repository/class/method; use a bounded type or wildcard meaningfully.
10. Use a safe iteration pattern when removing items from a collection.

## Menu requirements
Provide a menu with options similar to:
1. List rooms
2. Search availability
3. Create reservation
4. List reservations
5. Check in
6. Add folio charge
7. Checkout and print invoice
8. Exit

The program must validate input and return to the menu after recoverable errors. Do not use empty catch blocks.

## Edge cases to demonstrate
- Check-out date earlier than or equal to check-in date
- Guest count is zero, negative or above room capacity
- Unknown confirmation number
- Room already reserved for an overlapping date range
- Attempt to check in an expired/invalid reservation
- Attempt to add a zero or negative charge
- Attempt to checkout twice
- Invoice calculation with a tax rate and decimal amounts

## AI-assisted code review
Use Copilot (or another permitted coding assistant) to generate one small Java snippet relevant to this application. In your submission:
- Include the original generated snippet or a clear excerpt.
- Identify at least one genuine flaw (for example, exposed mutable state, missing validation, incorrect equality, swallowed exception, or wrong collection).
- Fix it and explain why the correction is safer.

Do not accept generated code without reviewing and testing it.

## Memory-awareness note
Add a short note explaining:
- What a stack frame stores during a method call.
- Where objects are allocated and how references connect stack and heap.
- One memory pitfall relevant to this application and how you avoid it.

## Deliverables
1. Complete Maven project with standard source layout.
2. Console demo showing both flows and at least three edge cases.
3. README with build/run steps and collection/design decisions.
4. AI review note (can be in `AI-REVIEW.md`).
5. Git repository containing meaningful commits.
6. Tag the completed checkpoint as `v1.0-core-java`.

## Marking
See [RUBRIC.md](RUBRIC.md) for the full 100-mark breakdown.

**Assessment condition:** This is an individual practical. Be prepared to explain every class, collection choice, exception and business rule during the demo.
