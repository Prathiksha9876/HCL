package com.hcl.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record StudentPatchRequest(
    @Size(min = 1, max = 100, message = "Name must contain 1 to 100 characters")
    String name,

    @Email(message = "Email must be valid")
    @Size(max = 150, message = "Email must not exceed 150 characters")
    String email,

    @Min(value = 16, message = "Age must be at least 16")
    @Max(value = 120, message = "Age must not exceed 120")
    Integer age
) {}