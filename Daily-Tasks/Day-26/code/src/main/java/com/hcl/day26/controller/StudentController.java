package com.hcl.day26.controller;
import com.hcl.day26.dto.*;
import com.hcl.day26.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/students")
public class StudentController {
 private final StudentService studentService;
 public StudentController(StudentService studentService){this.studentService=studentService;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public StudentResponse create(@Valid @RequestBody StudentRequest request){return studentService.create(request);}
 @GetMapping("/{id}") public StudentResponse getById(@PathVariable Long id){return studentService.getById(id);}
}