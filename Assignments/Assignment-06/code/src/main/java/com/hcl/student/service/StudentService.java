package com.hcl.student.service;

import com.hcl.student.dto.StudentPatchRequest;
import com.hcl.student.dto.StudentRequest;
import com.hcl.student.dto.StudentResponse;
import com.hcl.student.entity.Student;
import com.hcl.student.exception.DuplicateEmailException;
import com.hcl.student.exception.StudentNotFoundException;
import com.hcl.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentResponse create(StudentRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateEmailException(request.email());
        }
        Student student = new Student(request.name(), request.email(), request.age());
        return toResponse(repository.save(student));
    }

    @Transactional(readOnly = true)
    public List<StudentResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponse findById(Long id) {
        return toResponse(getStudent(id));
    }

    public StudentResponse replace(Long id, StudentRequest request) {
        Student student = getStudent(id);
        if (repository.existsByEmailAndIdNot(request.email(), id)) {
            throw new DuplicateEmailException(request.email());
        }
        student.setName(request.name());
        student.setEmail(request.email());
        student.setAge(request.age());
        return toResponse(repository.save(student));
    }

    public StudentResponse patch(Long id, StudentPatchRequest request) {
        Student student = getStudent(id);
        if (request.name() != null) student.setName(request.name().trim());
        if (request.email() != null) {
            if (repository.existsByEmailAndIdNot(request.email(), id)) {
                throw new DuplicateEmailException(request.email());
            }
            student.setEmail(request.email());
        }
        if (request.age() != null) student.setAge(request.age());
        return toResponse(repository.save(student));
    }

    public void delete(Long id) {
        Student student = getStudent(id);
        repository.delete(student);
    }

    private Student getStudent(Long id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    private StudentResponse toResponse(Student student) {
        return new StudentResponse(student.getId(), student.getName(),
                student.getEmail(), student.getAge());
    }
}