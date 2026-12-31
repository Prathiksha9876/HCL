public class Main {
    public static void main(String[] args) {
        System.out.println("---- Single Responsibility Principle ----");
        Order order = new Order("customer@example.com", 2000.00);
        OrderService orderService = new OrderService(
                new OrderValidator(), new OrderRepository(), new EmailService());
        orderService.placeOrder(order);

        System.out.println("\n---- Strategy Design Pattern ----");
        double price = 1000.00;
        System.out.printf("Original price: Rs. %.2f%n", price);
        System.out.printf("No discount: Rs. %.2f%n",
                new DiscountCalculator(new NoDiscount()).calculateFinalPrice(price));
        System.out.printf("10%% discount: Rs. %.2f%n",
                new DiscountCalculator(new TenPercentDiscount()).calculateFinalPrice(price));
        System.out.printf("20%% discount: Rs. %.2f%n",
                new DiscountCalculator(new TwentyPercentDiscount()).calculateFinalPrice(price));
    }
}
