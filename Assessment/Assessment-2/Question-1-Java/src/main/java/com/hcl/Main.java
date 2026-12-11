package com.hcl;

import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        service.addStudents();

        service.displayAllStudents();

        service.displayHighScorersUsingStreams();

        service.calculateAverageMarks();
        service.displayTopper();
        service.sortStudentsByMarks();
        service.groupStudentsByDepartment();
        // service.generateDepartmentReport();
        service.generateDepartmentReportAsync();
        System.out.println("\n========== STUDENT SEARCH ==========");

Optional<Student> result = service.findStudentById(999);
result.ifPresentOrElse(
        Student::displayStudent,
        () -> System.out.println("Student not found!")
);
 
    }  
}