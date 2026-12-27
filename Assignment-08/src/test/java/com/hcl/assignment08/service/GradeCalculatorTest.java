package com.hcl.assignment08.service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class GradeCalculatorTest {
    private final StudentService studentService = new StudentService(null);

    @ParameterizedTest
    @CsvSource({"0, C", "49, C", "50, B", "74, B", "75, A", "100, A"})
    void calculatesGradeAtBoundaryMarks(int marks, String expectedGrade) {
        assertEquals(expectedGrade, studentService.calculateGrade(marks));
    }
}