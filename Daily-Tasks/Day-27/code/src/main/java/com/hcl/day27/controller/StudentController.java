package com.hcl.day27.controller;
import com.hcl.day27.dto.*;
import com.hcl.day27.service.StudentService;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/students")
@Tag(name="Students",description="Student registration and retrieval")
public class StudentController {
 private final StudentService studentService;
 public StudentController(StudentService studentService){this.studentService=studentService;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 @Operation(summary="Register a student")
 @ApiResponse(responseCode="201",description="Student created")
 @ApiResponse(responseCode="400",description="Validation failed")
 public StudentResponse create(@Valid @RequestBody StudentRequest request){return studentService.create(request);}
 @GetMapping("/{id}") @Operation(summary="Get a student by ID")
 @ApiResponse(responseCode="200",description="Student found")
 @ApiResponse(responseCode="404",description="Student not found")
 public StudentResponse getById(@PathVariable Long id){return studentService.getById(id);}
}