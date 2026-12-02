import java.util.List;
import java.util.Optional;

record Student(int studentId, String name, int marks) {
}

public class ModernJava {

    // Switch expression maps marks to a grade.
    private static String getGrade(int marks) {
        return switch (marks / 10) {
            case 10, 9 -> "A";
            case 8 -> "B";
            case 7 -> "C";
            case 6 -> "D";
            case 5 -> "E";
            default -> "F";
        };
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
            new Student(101, "Arun", 85),
            new Student(102, "Bala", 42),
            new Student(103, "Charan", 67),
            new Student(104, "Divya", 38),
            new Student(105, "Esha", 91),
            new Student(106, "Farhan", 50),
            new Student(107, "Gokul", 73),
            new Student(108, "Hema", 29),
            new Student(109, "Ishaan", 56),
            new Student(110, "Janani", 64)
        );

        // Stream pipeline: count passed students, find highest mark,
        // and calculate the average mark.
        long passedCount = students.stream()
            .filter(student -> student.marks() >= 50)
            .count();

        int highestMark = students.stream()
            .mapToInt(Student::marks)
            .max()
            .orElse(0);

        double averageMark = students.stream()
            .mapToInt(Student::marks)
            .average()
            .orElse(0.0);

        // Optional safely handles a search that may return no student.
        int searchId = 105;
        Optional<Student> foundStudent = students.stream()
            .filter(student -> student.studentId() == searchId)
            .findFirst();

        String searchResult = foundStudent
            .map(student -> student.name() + " ("
                + student.marks() + " marks)")
            .orElse("No student found with ID " + searchId);

        // Text block creates a multi-line report.
        String report = """
            STUDENT PERFORMANCE REPORT
            --------------------------
            Total students : %d
            Passed students: %d
            Highest mark   : %d
            Average mark   : %.2f

            Student search (ID %d): %s

            GRADE DETAILS
            -------------
            """.formatted(
                students.size(),
                passedCount,
                highestMark,
                averageMark,
                searchId,
                searchResult
            );

        System.out.println(report);

        // Display each student's grade using the switch expression.
        students.forEach(student ->
            System.out.printf(
                "ID: %d | Name: %-7s | Marks: %d | Grade: %s%n",
                student.studentId(),
                student.name(),
                student.marks(),
                getGrade(student.marks())
            )
        );

        // Demonstrate the Optional empty-result case as well.
        Optional<Student> missingStudent = students.stream()
            .filter(student -> student.studentId() == 999)
            .findFirst();

        System.out.println("\nMissing student search: "
            + missingStudent.map(Student::name)
                .orElse("No student found with ID 999"));
    }
}
