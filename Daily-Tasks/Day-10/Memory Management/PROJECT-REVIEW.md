# Hotel Booking Project – Memory Review

## Scope
This is a review checklist and a suggested conceptual diagram for the hotel booking system. The actual application source was not present when this exercise was prepared, so the object names and call flow below are illustrative and must be checked against the implementation.

## Suggested business method
`ReservationService.createReservation(...)`

## Stack and heap model

```mermaid
flowchart TB
  subgraph STACK["Thread stack – current request thread"]
    A["createReservation(...) frame\nlocal: request DTO, guestId, dates"]
    B["ReservationService frame\nlocal: repository/service references"]
    C["PricingStrategy frame\nlocal: nights, calculated amount"]
  end
  subgraph HEAP["JVM heap – shared object memory"]
    D["ReservationRequest object"]
    E["Guest / Reservation entities"]
    F["DateRange and BigDecimal objects"]
    G["Repository / EntityManager objects"]
    H["Temporary collections and query results"]
  end
  A --> D
  B --> E
  C --> F
  B --> G
  A --> H
```

## Review checklist
- [ ] No unbounded static collections retain guest, reservation, or request data.
- [ ] Request-scoped objects are not stored in application-wide singleton fields.
- [ ] Large query results are paginated rather than loaded all at once.
- [ ] Streams and temporary collections are not retained beyond their required scope.
- [ ] File, database, and network resources are closed using try-with-resources or framework-managed lifecycle.
- [ ] Avoid repeated `String` concatenation in loops when building reports or invoices; use `StringBuilder`.
- [ ] Do not keep unnecessary entity graphs or lazy-loaded relationships in long-lived caches.
- [ ] Caches have explicit size/expiry policies where applicable.
- [ ] Logs do not retain sensitive guest identity documents or personal information.

## Notes to complete after inspecting the project source
Record the actual method, objects allocated, collections created, resource ownership, and any risks found. Do not claim a checklist item is fixed until it has been verified in code.
