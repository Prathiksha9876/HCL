import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

public class ImmutableCollectionsAndModernAPIs {
    public static void main(String[] args) {
        // Immutable collections
        List<String> courses = List.of("Java", "SQL", "Spring");
        Map<Integer, String> students = Map.of(
                101, "Anu",
                102, "Bala",
                103, "Charan"
        );

        System.out.println("=== Immutable Collections ===");
        System.out.println("Courses: " + courses);
        System.out.println("Students: " + new TreeMap<>(students));
        System.out.println("First course: " + courses.get(0));
        System.out.println("Student 102: " + students.get(102));

        try {
            courses.add("Python");
        } catch (UnsupportedOperationException exception) {
            System.out.println("List modification blocked: unmodifiable list.");
        }

        try {
            students.put(104, "Divya");
        } catch (UnsupportedOperationException exception) {
            System.out.println("Map modification blocked: unmodifiable map.");
        }

        // Modern String methods
        String message = "  Java Modern APIs  ";
        String multiline = "Java\nCollections\nStreams";

        System.out.println("\n=== Modern String Methods ===");
        System.out.println("Original: [" + message + "]");
        System.out.println("strip(): [" + message.strip() + "]");
        System.out.println("isBlank(): " + "   ".isBlank());
        System.out.println("repeat(): " + "Hi! ".repeat(3));
        System.out.println("lines():");
        multiline.lines().forEach(line -> System.out.println("- " + line));
        System.out.println("formatted(): %s version %d".formatted("Java", 21));

        // Stream pipeline and validation
        List<String> names = List.of("Anu", "Bala", "Arun", "Divya", "Asha");
        List<String> result = names.stream()
                .filter(Objects::nonNull)
                .filter(name -> name.startsWith("A"))
                .map(String::toUpperCase)
                .sorted()
                .toList();

        boolean allUppercase = result.stream()
                .allMatch(name -> name.equals(name.toUpperCase()));
        boolean sorted = result.equals(result.stream().sorted().toList());

        System.out.println("\n=== Stream Pipeline ===");
        System.out.println("Original names: " + names);
        System.out.println("Names starting with A (uppercase, sorted): " + result);
        System.out.println("Number of matching names: " + result.size());
        System.out.println("Validation - all names uppercase: " + allUppercase);
        System.out.println("Validation - results sorted: " + sorted);
    }
}
