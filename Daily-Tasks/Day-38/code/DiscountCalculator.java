public class DiscountCalculator {
    private final DiscountStrategy discountStrategy;

    public DiscountCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateFinalPrice(double amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount cannot be negative");
        return discountStrategy.applyDiscount(amount);
    }
}
