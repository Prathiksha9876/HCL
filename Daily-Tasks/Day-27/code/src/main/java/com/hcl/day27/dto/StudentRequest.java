package com.hcl.day27.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
@Schema(description="Details required to register a student")
public class StudentRequest {
 @Schema(example="Meena") @NotBlank(message="Name is required") private String name;
 @Schema(example="meena@example.com") @NotBlank(message="Email is required") @Email(message="Enter a valid email") private String email;
 @Schema(example="21") @NotNull(message="Age is required") @Min(value=16,message="Age must be at least 16") private Integer age;
 public String getName(){return name;} public void setName(String name){this.name=name;}
 public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
 public Integer getAge(){return age;} public void setAge(Integer age){this.age=age;}
}