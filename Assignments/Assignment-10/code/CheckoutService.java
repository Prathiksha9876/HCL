public class CheckoutService {
    private final DiscountStrategy discountStrategy;
    private final OrderRepository orderRepository;

    // Constructor injection: depend on interfaces, not concrete implementations.
    public CheckoutService(DiscountStrategy discountStrategy,
                           OrderRepository orderRepository) {
        this.discountStrategy = discountStrategy;
        this.orderRepository = orderRepository;
    }

    public double checkout(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        double finalPrice = discountStrategy.calculateFinalPrice(order.getAmount());
        Order discountedOrder = new Order(order.getCustomerEmail(), finalPrice);
        orderRepository.save(discountedOrder);
        return finalPrice;
    }
}
