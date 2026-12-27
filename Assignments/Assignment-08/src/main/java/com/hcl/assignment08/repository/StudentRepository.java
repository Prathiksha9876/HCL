package com.hcl.assignment08.repository;

import com.hcl.assignment08.model.Student;
import java.util.Optional;

public interface StudentRepository {
    Optional<Student> findById(Long id);
    Student save(Student student);
}