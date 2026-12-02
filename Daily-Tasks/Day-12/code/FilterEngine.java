import java.math.BigDecimal;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FilterEngine {
    record Product(String name, String category, BigDecimal price, boolean inStock) {}

    public static void main(String[] args) {
        List<Product> products = List.of(
            new Product("Java Book", "Books", new BigDecimal("450.00"), true),
            new Product("Wireless Mouse", "Electronics", new BigDecimal("799.00"), true),
            new Product("Notebook", "Stationery", new BigDecimal("80.00"), false),
            new Product("USB Hub", "Electronics", new BigDecimal("599.00"), true),
            new Product("Pen Set", "Stationery", new BigDecimal("120.00"), true)
        );

        Predicate<Product> affordable = p -> p.price().compareTo(new BigDecimal("700.00")) <= 0;
        Predicate<Product> electronics = p -> p.category().equalsIgnoreCase("Electronics");
        Predicate<Product> available = Product::inStock;
        Predicate<Product> filter = affordable.and(available)
                .and(electronics.or(p -> p.category().equalsIgnoreCase("Books")));

        Function<Product, String> label = p -> p.name() + " — ₹" + p.price();
        Function<String, String> decorated = String::toUpperCase;
        Consumer<String> printer = System.out::println;
        Supplier<Product> defaultProduct = () ->
                new Product("Default Item", "General", new BigDecimal("0.00"), true);

        System.out.println("Filtered products:");
        products.stream().filter(filter).map(label.andThen(decorated)).forEach(printer);

        Product fallback = defaultProduct.get();
        System.out.println("Supplier default: " + fallback.name());

        System.out.println("\nMethod-reference examples:");
        products.stream().map(Product::name).forEach(System.out::println);
    }
}
