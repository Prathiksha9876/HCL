import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SalesAnalytics {
    record Order(String customer, String category, String status,
                 BigDecimal amount, int itemCount, List<String> products) {}

    public static void main(String[] args) {
        List<Order> orders = sampleOrders(1000);

        Map<String, BigDecimal> revenueByCategory = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::category,
                        Collectors.mapping(Order::amount,
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));

        List<String> topThreeCustomers = orders.stream()
                .collect(Collectors.groupingBy(Order::customer,
                        Collectors.mapping(Order::amount,
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))))
                .entrySet().stream()
                .sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed())
                .limit(3)
                .map(e -> e.getKey() + " = ₹" + e.getValue())
                .toList();

        Map<Boolean, List<Order>> byCompletion = orders.stream()
                .collect(Collectors.partitioningBy(o -> o.status().equals("COMPLETED")));

        double averageBasketSize = orders.stream()
                .collect(Collectors.averagingInt(Order::itemCount));

        String productList = orders.stream()
                .flatMap(o -> o.products().stream())
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));

        long completed = byCompletion.get(true).size();
        long pending = byCompletion.get(false).size();

        System.out.println("Orders analysed: " + orders.size());
        System.out.println("\nRevenue by category:");
        revenueByCategory.forEach((category, revenue) ->
                System.out.println(category + ": ₹" + revenue));
        System.out.println("\nTop 3 customers:");
        topThreeCustomers.forEach(System.out::println);
        System.out.println("\nStatus partition: completed=" + completed + ", other=" + pending);
        System.out.printf("\nAverage basket size: %.2f items%n", averageBasketSize);
        System.out.println("\nDistinct products: " + productList);
    }

    private static List<Order> sampleOrders(int count) {
        String[] customers = {"Asha", "Bala", "Charan", "Divya", "Eshan"};
        String[] categories = {"Books", "Electronics", "Home"};
        String[] statuses = {"COMPLETED", "PENDING", "CANCELLED"};
        String[][] productNames = {
            {"Java Book", "Clean Code"}, {"Mouse", "Keyboard"}, {"Lamp", "Bottle"}
        };
        List<Order> orders = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int categoryIndex = i % categories.length;
            BigDecimal amount = BigDecimal.valueOf(250L + (i * 37L) % 1750L, 2);
            orders.add(new Order(
                    customers[i % customers.length],
                    categories[categoryIndex],
                    statuses[i % statuses.length],
                    amount,
                    1 + i % 5,
                    List.of(productNames[categoryIndex])));
        }
        return orders;
    }
}
