# Day-14 — Optional & Date/Time

## Workbook topic
**Optional & Date/Time** (Week 3, Sprint 2; Module 2)

### Sub-topics
- Optional class patterns (avoid null)
- `java.time` API

### Key concepts
`Optional.of`, `ofNullable`, `empty`, `map`, `flatMap`, `orElse`, `orElseGet`, `orElseThrow`; when NOT to use Optional (fields, parameters); `LocalDate`, `LocalDateTime`, `ZonedDateTime`, `Duration`, `Period`, `DateTimeFormatter`, and time zones.

## Hands-on task — Subscription Calculator
Build a subscription calculator that computes expiry dates, days remaining, grace periods, and IST/UTC conversions using `java.time`. Refactor a null-heavy lookup service to return Optional and use `orElseThrow` with a custom exception.

Run:
```bash
cd code
javac SubscriptionCalculator.java
java SubscriptionCalculator
```

## Project task
Make every find-by-id operation in your project return `Optional`; move all dates to `java.time` (due dates, slots, expiry).

**Deliverable:** `SubscriptionCalculator.java`  
**Git commit:** `day-14: optional-date-time`  
**Done when:** No method returns null; no `java.util.Date`.
