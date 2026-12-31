public class Order {
    private final String customerEmail;
    private final double amount;

    public Order(String customerEmail, double amount) {
        this.customerEmail = customerEmail;
        this.amount = amount;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public double getAmount() {
        return amount;
    }
}
