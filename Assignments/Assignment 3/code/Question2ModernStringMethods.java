public class Question2ModernStringMethods {
    public static void main(String[] args) {
        String message = "  Java Modern APIs  ";
        String multiline = "Java\nCollections\nStreams";

        System.out.println("Original: [" + message + "]");
        System.out.println("strip(): [" + message.strip() + "]");
        System.out.println("isBlank(): " + "   ".isBlank());
        System.out.println("repeat(): " + "Hi! ".repeat(3));
        System.out.println("lines():");
        multiline.lines().forEach(line -> System.out.println("- " + line));
        System.out.println("formatted(): %s version %d".formatted("Java", 21));
    }
}
