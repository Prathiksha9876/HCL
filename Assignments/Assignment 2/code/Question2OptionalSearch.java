import java.util.List;
import java.util.Optional;

record Student(int studentId, String name, int marks) {}

public class Question2OptionalSearch {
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

        int existingId = 105;
        Optional<Student> foundStudent = students.stream()
            .filter(student -> student.studentId() == existingId)
            .findFirst();

        String foundMessage = foundStudent
            .map(student -> "Found: " + student.name()
                + " | Marks: " + student.marks())
            .orElse("No student found with ID " + existingId);
        System.out.println(foundMessage);

        int missingId = 999;
        Optional<Student> missingStudent = students.stream()
            .filter(student -> student.studentId() == missingId)
            .findFirst();

        String missingMessage = missingStudent
            .map(student -> "Found: " + student.name())
            .orElse("No student found with ID " + missingId);
        System.out.println(missingMessage);
    }
}
