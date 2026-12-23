import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest
    @CsvSource({
            "100, A",
            "95, A",
            "90, A",
            "89, B",
            "80, B",
            "79, C",
            "70, C",
            "69, D",
            "60, D",
            "59, E",
            "40, E",
            "39, F",
            "0, F",
            "-1, 'Invalid Marks'",
            "101, 'Invalid Marks'"
    })
    void shouldReturnCorrectGradeForGivenMarks(int marks, String expectedGrade) {
        String actualGrade = calculator.calculateGrade(marks);
        assertEquals(expectedGrade, actualGrade);
    }
}
