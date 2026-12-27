# Day 35 – Code Coverage Report and Uncovered Lines

## Objective
I configured JaCoCo to generate a code coverage report and used a deliberately untested branch to understand uncovered code.

## What I implemented
- Created a discount calculator with two decision branches.
- Added a JUnit 5 test for the discount-applied case.
- Configured JaCoCo in Maven to create an HTML coverage report.
- Documented why the no-discount branch is uncovered and how to cover it.

## Generate the report
Run this inside the `code` folder:

```bash
mvn clean verify
```

Open the generated report:

`target/site/jacoco/index.html`

## Understanding uncovered lines
The test checks an amount of 1,500, so the 10% discount branch executes. The amount-below-1,000 branch is not exercised by the current test and appears as uncovered in the report. Add a test using an amount such as 500 to cover that branch.

Coverage shows which code was executed by tests. It does not prove that the code is correct or that every important scenario has been tested.
