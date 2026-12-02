import java.util.List;

record Student(int studentId, String name, int marks) {}

public class Question3ReportAndGrades {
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

        String report = """
            STUDENT GRADE REPORT
            --------------------
            Total students: %d
            """.formatted(students.size());

        System.out.println(report);
        System.out.println("GRADE DETAILS");
        System.out.println("-------------");

        students.forEach(student -> System.out.printf(
            "ID: %d | Name: %-7s | Marks: %d | Grade: %s%n",
            student.studentId(), student.name(), student.marks(),
            getGrade(student.marks())
        ));
    }
}
