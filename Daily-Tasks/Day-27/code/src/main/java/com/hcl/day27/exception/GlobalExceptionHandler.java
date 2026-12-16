package com.hcl.day27.exception;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
 @ExceptionHandler(StudentNotFoundException.class)
 public ResponseEntity<Map<String,Object>> handleStudentNotFound(StudentNotFoundException ex){
  Map<String,Object> body=Map.of("timestamp",LocalDateTime.now().toString(),"status",404,"error","Not Found","message",ex.getMessage());
  return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
 }
}