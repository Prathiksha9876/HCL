package com.hcl.day26.service;
import com.hcl.day26.dto.*;
import com.hcl.day26.exception.StudentNotFoundException;
import org.springframework.stereotype.Service;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;
@Service
public class StudentService {
 private final ConcurrentMap<Long,StudentResponse> students=new ConcurrentHashMap<>();
 private final AtomicLong sequence=new AtomicLong();
 public StudentResponse create(StudentRequest request){
  long id=sequence.incrementAndGet();
  StudentResponse student=new StudentResponse(id,request.getName(),request.getEmail(),request.getAge());
  students.put(id,student); return student;
 }
 public StudentResponse getById(Long id){
  StudentResponse student=students.get(id);
  if(student==null) throw new StudentNotFoundException(id);
  return student;
 }
}