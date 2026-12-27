package com.hcl.assignment08.service;

import com.hcl.assignment08.model.Student;
import com.hcl.assignment08.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock private StudentRepository studentRepository;
    @InjectMocks private StudentService studentService;

    @Test
    void getStudentReturnsStudentWhenFound() {
        Student student = new Student(1L, "Anu", 85);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        Student result = studentService.getStudent(1L);
        assertEquals("Anu", result.getName());
        verify(studentRepository).findById(1L);
    }

    @Test
    void getStudentThrowsExceptionWhenNotFound() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> studentService.getStudent(99L));
    }

    @Test
    void addStudentSavesValidStudent() {
        Student student = new Student(null, "Ravi", 78);
        when(studentRepository.save(student)).thenReturn(new Student(2L, "Ravi", 78));
        Student result = studentService.addStudent(student);
        assertEquals(2L, result.getId());
        verify(studentRepository, times(1)).save(student);
    }

    @Test
    void addStudentRejectsMarksOutsideRange() {
        Student student = new Student(null, "Ravi", 101);
        assertThrows(IllegalArgumentException.class, () -> studentService.addStudent(student));
        verify(studentRepository, never()).save(any());
    }
}