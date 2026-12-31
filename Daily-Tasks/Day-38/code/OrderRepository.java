public class OrderRepository {
    public void save(Order order) {
        // Demonstration only: a real application would save to a database.
        System.out.println("Order saved. Amount: Rs. " + order.getAmount());
    }
}
