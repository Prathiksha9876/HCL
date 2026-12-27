package com.hcl.assignment08.repository;

import com.hcl.assignment08.model.Student;
import org.springframework.stereotype.Repository;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryStudentRepository implements StudentRepository {
    private final Map<Long, Student> students = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public InMemoryStudentRepository() {
        students.put(1L, new Student(1L, "Anu", 85));
    }
    @Override
    public Optional<Student> findById(Long id) {
        return Optional.ofNullable(students.get(id));
    }
    @Override
    public Student save(Student student) {
        if (student.getId() == null) {
            student.setId(nextId.incrementAndGet());
        }
        students.put(student.getId(), student);
        return student;
    }
}