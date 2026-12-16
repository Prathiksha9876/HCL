package com.hcl.day24.controller;
import com.hcl.day24.dto.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.concurrent.atomic.AtomicLong;
@RestController
@RequestMapping("/api/students")
public class StudentController {
 private final AtomicLong sequence=new AtomicLong();
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public StudentResponse create(@Valid @RequestBody StudentRequest request){
  return new StudentResponse(sequence.incrementAndGet(),request.getName(),request.getEmail(),request.getAge());
 }
}