# Day-11 – AI Integration (Core Java)

Source: `Daily Plan` row for **AI Integration (Core Java)** in `PROJECT LIST & RUBRICS (3).xlsx`.

## Workbook tasks
1. Generate a `Student` POJO with a vague prompt and a specific prompt; compare the outputs.
2. Generate a `StudentService`; record at least five genuine issues found and fixed.
3. For the Hotel Room Booking & Front-Desk System, generate one more entity and repository with Copilot, review it, start `AI-USAGE.md`, and implement FR7–FR8.

## Prompt comparison

**Vague prompt:**
> Create a Student POJO in Java.

**Specific prompt:**
> Create an immutable Java 21 Student class with private final id, name and enrolledCourses fields; validate nonblank id/name; defensively copy the courses list; expose read-only accessors; implement value-based equals, hashCode and a useful toString; do not use external libraries.

The vague prompt leaves design decisions unspecified. The specific prompt states immutability, validation, defensive copying and equality requirements. `code/Day11Demo.java` implements the specific requirements as a nested Student class.

## StudentService review
See `AI-REVIEW.md` for eight review findings and their corrections. The checked-in service uses constructor injection, validates inputs, prevents duplicate IDs and returns Optional for lookup.

## Hotel project additions
- `GuestProfile`, `GuestProfileRepository`, `InMemoryGuestProfileRepository`: example new entity and repository.
- `InvoiceCalculator`: FR7 invoice subtotal, tax and total using BigDecimal.
- `OccupancyReport`: FR8 occupancy percentage and ADR using room-night counts and room revenue.

**Integration note:** these are compile-ready Core Java examples, not wired into the existing Spring Boot services or database. Connect them to the actual booking-service, persistence model, configured tax rules and reporting queries before claiming full project integration.

## Build and run
Requires JDK 21.

```bash
mkdir -p out
javac -Xlint:all -Werror -d out code/Day11Demo.java
java -cp out Day11Demo
```

Expected demonstration values:
- FR7: subtotal `13500.00`, tax `1620.00`, total `15120.00` at a sample 12% rate.
- FR8: occupancy `75.00%`, ADR `2000.00` for 225 sold of 300 available room-nights and `450000.00` room revenue.

Tax and amounts are demonstration inputs, not a statement of the applicable hotel tax rate.
