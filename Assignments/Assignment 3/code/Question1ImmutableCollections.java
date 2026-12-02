import java.util.List;
import java.util.Map;

public class Question1ImmutableCollections {
    public static void main(String[] args) {
        List<String> courses = List.of("Java", "SQL", "Spring");
        Map<Integer, String> studentNames = Map.of(
                101, "Anu",
                102, "Bala",
                103, "Charan"
        );

        System.out.println("Courses: " + courses);
        System.out.println("Student names: " + new java.util.TreeMap<>(studentNames));
        System.out.println("First course: " + courses.get(0));
        System.out.println("Student 102: " + studentNames.get(102));

        try {
            courses.add("Python");
        } catch (UnsupportedOperationException exception) {
            System.out.println("Modification blocked: List.of() creates an unmodifiable list.");
        }

        try {
            studentNames.put(104, "Divya");
        } catch (UnsupportedOperationException exception) {
            System.out.println("Modification blocked: Map.of() creates an unmodifiable map.");
        }
    }
}
