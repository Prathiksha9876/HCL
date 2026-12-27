package com.hcl.assignment08.controller;

import com.hcl.assignment08.model.Student;
import com.hcl.assignment08.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {
    @Autowired private MockMvc mockMvc;
    @MockBean private StudentService studentService;

    @Test
    void getStudentReturnsStudentJson() throws Exception {
        when(studentService.getStudent(1L)).thenReturn(new Student(1L, "Anu", 85));
        mockMvc.perform(get("/students/1").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Anu"))
                .andExpect(jsonPath("$.marks").value(85));
    }
}