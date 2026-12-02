import java.util.List;

record Student(int studentId, String name, int marks) {}

public class Question1StreamStatistics {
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

        System.out.println("Total students: " + students.size());
        System.out.println("Passed students: " + passedCount);
        System.out.println("Highest mark: " + highestMark);
        System.out.printf("Average mark: %.2f%n", averageMark);
    }
}
