import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GenericToolkit {
    public static final class Pair<K, V> {
        private final K key;
        private final V value;
        public Pair(K key, V value) {
            this.key = Objects.requireNonNull(key);
            this.value = Objects.requireNonNull(value);
        }
        public K getKey() { return key; }
        public V getValue() { return value; }
        @Override public String toString() { return "Pair{key=" + key + ", value=" + value + "}"; }
    }

    public static final class Box<T extends Number> {
        private final T value;
        public Box(T value) { this.value = Objects.requireNonNull(value); }
        public T getValue() { return value; }
        public double asDouble() { return value.doubleValue(); }
        @Override public String toString() { return "Box{" + value + "}"; }
    }

    public static <T extends Comparable<T>> T max(T first, T second) {
        Objects.requireNonNull(first);
        Objects.requireNonNull(second);
        return first.compareTo(second) >= 0 ? first : second;
    }

    // Producer: read Number values from any subtype list.
    public static double sumNumbers(List<? extends Number> values) {
        double total = 0;
        for (Number value : values) total += value.doubleValue();
        return total;
    }

    // Consumer: write Integer values into Integer or a supertype list.
    public static void addSampleIntegers(List<? super Integer> destination) {
        destination.add(10);
        destination.add(20);
        destination.add(30);
    }

    public static <T> void copyAll(List<? extends T> source, List<? super T> destination) {
        for (T item : source) destination.add(item);
    }

    private static final class Product {
        private final String id;
        private final String name;
        private final BigDecimal price;
        private final int stock;
        Product(String id, String name, BigDecimal price, int stock) {
            this.id = Objects.requireNonNull(id);
            this.name = Objects.requireNonNull(name);
            this.price = Objects.requireNonNull(price);
            if (stock < 0) throw new IllegalArgumentException("stock cannot be negative");
            this.stock = stock;
        }
        @Override public String toString() {
            return id + " | " + name + " | Rs." + price.toPlainString() + " | stock=" + stock;
        }
    }

    public static List<Product> readProducts(Path csvPath) throws IOException {
        List<Product> products = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(csvPath)) {
            String header = reader.readLine();
            if (!"id,name,price,stock".equals(header)) throw new IOException("Unexpected CSV header");
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) continue;
                String[] fields = line.split(",", -1);
                if (fields.length != 4) throw new IOException("Invalid CSV row at line " + lineNumber);
                try {
                    products.add(new Product(fields[0].trim(), fields[1].trim(),
                        new BigDecimal(fields[2].trim()), Integer.parseInt(fields[3].trim())));
                } catch (NumberFormatException ex) {
                    throw new IOException("Invalid number at line " + lineNumber, ex);
                }
            }
        }
        return products;
    }

    private static final class DemoResource implements AutoCloseable {
        private final String name;
        DemoResource(String name) {
            this.name = name;
            System.out.println("open  " + name);
        }
        String getName() { return name; }
        @Override public void close() { System.out.println("close " + name); }
    }

    private static void demonstrateCloseOrder() {
        System.out.println("\nTRY-WITH-RESOURCES CLOSE ORDER");
        try (DemoResource first = new DemoResource("first");
             DemoResource second = new DemoResource("second");
             DemoResource third = new DemoResource("third")) {
            System.out.println("inside resource scope: " + first.getName() + ", "
                + second.getName() + ", " + third.getName());
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("PAIR<K, V>");
        System.out.println(new Pair<>("DELUXE", 12));

        System.out.println("\nBOX<T EXTENDS NUMBER>");
        Box<Integer> integerBox = new Box<>(42);
        Box<BigDecimal> decimalBox = new Box<>(new BigDecimal("19.95"));
        System.out.println(integerBox + ", asDouble=" + integerBox.asDouble());
        System.out.println(decimalBox + ", asDouble=" + decimalBox.asDouble());

        System.out.println("\nBOUNDED GENERIC METHOD max()");
        System.out.println("max(18, 27) = " + max(18, 27));
        System.out.println("max(pear, apple) = " + max("pear", "apple"));

        System.out.println("\nWILDCARDS AND PECS");
        System.out.println("sumNumbers = " + sumNumbers(List.of(2, 4, 6, 8)));
        List<Number> numberSink = new ArrayList<>();
        addSampleIntegers(numberSink);
        System.out.println("integer values added to List<Number> = " + numberSink);
        List<Number> destination = new ArrayList<>();
        copyAll(List.of(7, 8, 9), destination);
        System.out.println("copied using extends/super = " + destination);

        Path csvPath = args.length > 0 ? Path.of(args[0]) : Path.of("data", "products.csv");
        System.out.println("\nPRODUCTS READ WITH TRY-WITH-RESOURCES");
        readProducts(csvPath).forEach(System.out::println);
        demonstrateCloseOrder();
    }
}
