package com.hcl.day25.service;
import com.hcl.day25.dto.*;
import org.springframework.stereotype.Service;
import java.util.concurrent.atomic.AtomicLong;
@Service
public class StudentService {
 private final AtomicLong sequence=new AtomicLong();
 public StudentResponse create(StudentRequest request){
  return new StudentResponse(sequence.incrementAndGet(),request.getName(),request.getEmail(),request.getAge());
 }
}