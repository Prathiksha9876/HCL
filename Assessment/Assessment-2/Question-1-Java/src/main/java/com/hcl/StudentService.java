
package com.hcl;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.Comparator;
import java.util.Optional;

import java.util.Map;
// import java.util.concurrent.CompletableFuture;
import java.util.DoubleSummaryStatistics;
import java.util.stream.Collectors;
public class StudentService {

    private List<Student> students = new ArrayList<>();

    // Add 10 student records
    public void addStudents() {

        students.add(new Student(101, "Rahul", "Computer Science", 5, 85, 90, 80));
        students.add(new Student(102, "Priya", "Information Technology", 5, 92, 88, 95));
        students.add(new Student(103, "Arun", "Mechanical", 4, 65, 70, 68));
        students.add(new Student(104, "Divya", "Computer Science", 5, 78, 82, 85));
        students.add(new Student(105, "Karthik", "Electronics", 4, 55, 60, 58));
        students.add(new Student(106, "Sneha", "Information Technology", 5, 90, 94, 91));
        students.add(new Student(107, "Vijay", "Mechanical", 4, 72, 75, 70));
        students.add(new Student(108, "Anjali", "Computer Science", 5, 95, 96, 98));
        students.add(new Student(109, "Ravi", "Electronics", 4, 80, 85, 82));
        students.add(new Student(110, "Meena", "Information Technology", 5, 68, 72, 75));
    }

    // Display all students
    public void displayAllStudents() {

        System.out.println("\n========== ALL STUDENTS ==========");

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Display students scoring above 75% using Predicate
    // public void displayHighScorers() {

    //     System.out.println("\n========== STUDENTS ABOVE 75% ==========");

    //     Predicate<Student> highScorer =
    //             student -> student.getPercentage() > 75;

    //     for (Student student : students) {
    //         if (highScorer.test(student)) {
    //             student.displayStudent();
    //         }
    //     }
    // }

    // Display students scoring above 75% using Streams
    public void displayHighScorersUsingStreams() {

        System.out.println("\n========== HIGH SCORERS USING STREAMS ==========");

        Predicate<Student> highScorer =
                student -> student.getPercentage() > 75;

        students.stream()
                .filter(highScorer)
                .forEach(Student::displayStudent);
    }

    // Calculate average percentage using Streams
    public void calculateAverageMarks() {

        System.out.println("\n========== AVERAGE STUDENT PERFORMANCE ==========");

        double averagePercentage = students.stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);

        System.out.printf("Average Percentage: %.2f%%%n",
                averagePercentage);
    }

    // Find student with highest total marks
    public void displayTopper() {

        System.out.println("\n========== TOPPER ==========");

        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(Student::getTotalMarks));

        topper.ifPresentOrElse(
                student -> {
                    System.out.println("Topper Details:");
                    student.displayStudent();
                },
                () -> System.out.println("No student records available.")
        );
    }

    // Sort students by total marks in descending order
    public void sortStudentsByMarks() {

        System.out.println("\n========== STUDENTS RANKED BY MARKS ==========");

        students.stream()
                .sorted(
                    Comparator.comparingDouble(Student::getTotalMarks)
                              .reversed()
                )
                .forEach(student -> {
                    System.out.println(
                        student.getStudentName()
                        + " - Total Marks: "
                        + student.getTotalMarks()
                    );
                });
    }
   
      public void groupStudentsByDepartment() {

    System.out.println("\n========== STUDENTS GROUPED BY DEPARTMENT ==========");

    Map<String, List<Student>> departmentGroups =
            students.stream()
                    .collect(Collectors.groupingBy(Student::getDepartment));

    departmentGroups.forEach((department, studentList) -> {

        System.out.println("\nDepartment: " + department);

        studentList.forEach(student ->
                System.out.println(
                        student.getStudentName()
                        + " - "
                        + student.getPercentage()
                        + "%"
                )
        );
    });
}
   public void generateDepartmentReport() {

    System.out.println("\n========== DEPARTMENT PERFORMANCE REPORT ==========");

    Map<String, DoubleSummaryStatistics> report =
            students.stream()
                    .collect(Collectors.groupingBy(
                            Student::getDepartment,
                            Collectors.summarizingDouble(Student::getPercentage)
                    ));

    report.forEach((department, stats) -> {

        System.out.println("\nDepartment: " + department);

        System.out.println("Number of Students: " + stats.getCount());

        System.out.printf("Average Percentage: %.2f%%%n",
                stats.getAverage());

        System.out.printf("Highest Percentage: %.2f%%%n",
                stats.getMax());

        System.out.printf("Lowest Percentage: %.2f%%%n",
                stats.getMin());

        System.out.println("----------------------------------");
    });
}
   public Optional<Student> findStudentById(int studentId) {

    return students.stream()
            .filter(student -> student.getStudentId() == studentId)
            .findFirst();
}
// public void generateDepartmentReportAsync() {

//     System.out.println("\n========== ASYNC REPORT GENERATION ==========");

//     CompletableFuture<Void> future =
//             CompletableFuture.runAsync(() -> {

//                 System.out.println("Generating report in background...");

//                 generateDepartmentReport();

//             });

//     future.join();

//     System.out.println("Asynchronous report generation completed!");
// }
    // Return student list
    public List<Student> getStudents() {
    return List.copyOf(students);
}
}
