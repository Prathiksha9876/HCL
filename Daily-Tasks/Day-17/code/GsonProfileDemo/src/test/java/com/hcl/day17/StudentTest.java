package com.hcl.day17;

import com.google.gson.Gson;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class StudentTest {
    @Test
    void shouldParseStudentJson() {
        String json = """
                {"name":"Ananya","age":22,"course":"Java Full Stack"}
                """;

        Student student = new Gson().fromJson(json, Student.class);

        assertNotNull(student);
        assertEquals("Ananya", student.getName());
        assertEquals(22, student.getAge());
        assertEquals("Java Full Stack", student.getCourse());
    }
}
