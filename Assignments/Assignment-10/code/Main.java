public class Main {
    public static void main(String[] args) {
        System.out.println("---- SRP Refactoring ----");
        Order order = new Order("guest@example.com", 2000.00);

        OrderService orderService = new OrderService(
                new OrderValidator(),
                new InMemoryOrderRepository(),
                new EmailService()
        );
        orderService.placeOrder(order);

        System.out.println("\n---- Strategy Pattern and Constructor Injection ----");
        OrderRepository repository = new InMemoryOrderRepository();

        CheckoutService regularCheckout =
                new CheckoutService(new NoDiscountStrategy(), repository);
        double regularPrice = regularCheckout.checkout(
                new Order("guest@example.com", 1000.00));
        System.out.printf("Price without discount: Rs. %.2f%n", regularPrice);

        CheckoutService offerCheckout =
                new CheckoutService(new PercentageDiscountStrategy(15), repository);
        double offerPrice = offerCheckout.checkout(
                new Order("guest@example.com", 1000.00));
        System.out.printf("Price with 15%% discount: Rs. %.2f%n", offerPrice);
    }
}
