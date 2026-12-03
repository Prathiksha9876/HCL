import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

class Student {
    private final int id;
    private final String name;
    private final double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    int getId() {
        return id;
    }

    void display() {
        System.out.printf("%-8d %-18s %6.2f%n", id, name, marks);
    }
}

public class StudentRecordApp {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(101, "Ananya", 87.5));
        students.add(new Student(102, "Rahul", 91.0));
        students.add(new Student(103, "Meera", 78.5));

        System.out.println("STUDENT RECORD APPLICATION");
        System.out.println("------------------------------------");
        System.out.printf("%-8s %-18s %6s%n", "ID", "NAME", "MARKS");
        for (Student student : students) {
            student.display();
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("\nEnter student ID to search: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a numeric student ID.");
                return;
            }

            int searchId = scanner.nextInt();
            Optional<Student> result = students.stream()
                    .filter(student -> student.getId() == searchId)
                    .findFirst();

            if (result.isPresent()) {
                System.out.println("\nStudent found:");
                System.out.printf("%-8s %-18s %6s%n", "ID", "NAME", "MARKS");
                result.get().display();
            } else {
                System.out.println("No student found with ID " + searchId + ".");
            }
        }
    }
}
