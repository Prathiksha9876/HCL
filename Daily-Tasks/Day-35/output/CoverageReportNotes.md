# Day 35 – Coverage Report Notes

## Command used
```bash
mvn clean verify
```

## Report location
`code/target/site/jacoco/index.html`

## Uncovered code explanation
The test calls `calculateFinalPrice(1500.0)`. Therefore, the condition is true and the discount return statement runs.

The return statement for amounts below 1,000 is not reached by this test. JaCoCo marks that instruction/line as uncovered. This is an intentional example of an uncovered branch, not a build failure.

## To cover the remaining branch
Add this test to `DiscountCalculatorTest`:

```java
@Test
void shouldReturnOriginalPriceWhenAmountIsBelowOneThousand() {
    assertEquals(500.0, calculator.calculateFinalPrice(500.0), 0.001);
}
```

After adding it, run `mvn clean verify` again and compare the updated report.

## Important point
A coverage percentage tells how much code was executed during tests. It does not guarantee correctness, test quality, or that all edge cases have been checked.
