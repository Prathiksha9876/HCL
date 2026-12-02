import java.util.List;
import java.util.Objects;

public class Question3StreamPipelineAndValidation {
    public static void main(String[] args) {
        List<String> names = List.of("Anu", "Bala", "Arun", "Divya", "Asha");

        // Example of a readable stream pipeline:
        // filter -> map -> sorted -> collect
        List<String> result = names.stream()
                .filter(Objects::nonNull)
                .filter(name -> name.startsWith("A"))
                .map(String::toUpperCase)
                .sorted()
                .toList();

        System.out.println("Original names: " + names);
        System.out.println("Names starting with A (uppercase, sorted): " + result);
        System.out.println("Number of matching names: " + result.size());

        // Simple validation checks for the pipeline result.
        boolean allUppercase = result.stream()
                .allMatch(name -> name.equals(name.toUpperCase()));
        boolean sorted = result.equals(result.stream().sorted().toList());

        System.out.println("Validation - all names uppercase: " + allUppercase);
        System.out.println("Validation - results sorted: " + sorted);
    }
}
