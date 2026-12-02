# AI-generated code review – StudentService

The following are representative defects to look for in a first-draft AI answer. They are review findings against intentionally flawed candidate patterns, not claims that the corrected files contain these defects.

| # | Flawed candidate pattern | Why it is a problem | Correction |
|---|---|---|---|
| 1 | Public mutable fields such as `public String name` | Bypasses encapsulation and validation. | Private final fields and accessors. |
| 2 | Return the internal mutable courses list | Callers can mutate state unexpectedly. | `List.copyOf` defensive copy. |
| 3 | Compare IDs with `==` | String reference identity is not value equality. | Use value-based equality/map key lookup. |
| 4 | Override `equals` but omit `hashCode` | Hash-based collections can behave inconsistently. | Implement both consistently. |
| 5 | Accept null/blank IDs and names | Invalid entities can enter the service. | Validate at entity/service boundaries. |
| 6 | Catch broad `Exception` and return null | Hides failures and creates ambiguous null results. | Fail explicitly; use Optional for lookup. |
| 7 | Instantiate repository inside service | Couples business logic to storage. | Constructor-inject repository abstraction. |
| 8 | Silently overwrite duplicate student IDs | Can replace existing data unexpectedly. | Reject duplicate registration explicitly. |

## Review conclusion
The checked-in `StudentService` demonstrates the corrections above. A production service should additionally define update semantics, transaction boundaries, concurrency behaviour and domain-specific exceptions.

## Checklist
- [x] Encapsulation and immutable state
- [x] Defensive collection copying
- [x] Consistent equals/hashCode
- [x] Null and blank input handling
- [x] No swallowed exceptions or null-as-error result
- [x] Dependency abstraction and constructor injection
- [x] Duplicate registration is explicit
- [ ] Add JUnit tests in the actual Maven module
- [ ] Compare with an actual Copilot-generated candidate and retain its review evidence
