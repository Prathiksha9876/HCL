# Day 32 – Parameterized Tests for Grade Calculator

## Objective
Implemented a Grade Calculator and tested it using JUnit 5 parameterized tests.

## Grade Calculation
- 90–100: A
- 80–89: B
- 70–79: C
- 60–69: D
- 40–59: E
- 0–39: F
- Marks below 0 or above 100: Invalid Marks

## Files
- `code/GradeCalculator.java` – contains the grade calculation logic.
- `code/GradeCalculatorTest.java` – contains parameterized test cases.
- `output/TestExecution.txt` – contains the test execution details.

## Concepts Used
- JUnit 5
- Unit testing
- Parameterized testing
- `@ParameterizedTest`
- `@CsvSource`
- `assertEquals()`

## Implementation Details
Created one test method and supplied multiple marks with their corresponding grades using `@CsvSource`. JUnit executes the same test method for each row of data.

The test cases cover every grade range, boundary values, zero marks, and invalid marks.

## Conclusion
Implemented and organized the Grade Calculator with parameterized tests. This approach avoids writing separate test methods for each input and makes it easier to verify different conditions.
