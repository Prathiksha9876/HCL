import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Student {
    private final int studentId;
    private final String name;
    private final int marks;

    public Student(int studentId, String name, int marks) {
        this.studentId = studentId;
        this.name = name;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }
}

public class StudentFilter {
    public static void main(String[] args) {
        // Store ten students in a collection.
        List<Student> students = Arrays.asList(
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

        // Predicate checks whether a student has passed.
        Predicate<Student> passedStudent =
            student -> student.getMarks() >= 50;

        // Function converts a Student object into display text.
        Function<Student, String> studentToString =
            student -> "ID: " + student.getStudentId()
                + " | Name: " + student.getName()
                + " | Marks: " + student.getMarks();

        // Consumer prints each display string.
        Consumer<String> printer = System.out::println;

        System.out.println("Students who scored 50 or above:");
        students.stream()
            .filter(passedStudent)
            .map(studentToString)
            .forEach(printer);
    }
}
