# Day 8 – Collections Framework Part 2

## Topic
Map; Comparable & Comparator; HashMap vs TreeMap.

## Daily task
Build an Employee Directory that demonstrates:
- HashMap lookup by employee ID.
- Frequency counting with Map.merge().
- TreeMap department report.
- Comparable natural ordering by employee ID.
- Top-five salary sorting with a chained Comparator.
- A second comparator for department and salary ordering.
- The equals() / hashCode() contract, including a deliberately broken example and its fix.

## Code
code/EmployeeDirectory.java

## Run
Requires JDK 11 or later.

```bash
javac code/EmployeeDirectory.java
java -cp code EmployeeDirectory
```

## Output
See output/output.txt for the captured console output.

## Project connection
The workbook's project task is to switch lookups to Maps, add a sorted report and two Comparators, and implement:
- FR4: Unpaid bookings auto-expire after hold time.
- FR5: Front desk can check in, assign a room and check out.
- FR6: Front desk can post charges to a folio.

This folder contains the standalone daily exercise. Project-specific FR4–FR6 changes require reviewing the existing hotel-booking source code first.
