public class PercentageDiscountStrategy implements DiscountStrategy {
    private final double percentage;

    public PercentageDiscountStrategy(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        this.percentage = percentage;
    }

    @Override
    public double calculateFinalPrice(double originalPrice) {
        return originalPrice - (originalPrice * percentage / 100);
    }
}
