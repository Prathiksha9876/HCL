public class OrderValidator {
    public void validate(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (order.getCustomerEmail() == null ||
                !order.getCustomerEmail().contains("@")) {
            throw new IllegalArgumentException("Valid customer email is required");
        }
        if (order.getAmount() <= 0) {
            throw new IllegalArgumentException("Order amount must be greater than zero");
        }
    }
}
