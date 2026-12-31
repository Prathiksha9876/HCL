public class NoDiscountStrategy implements DiscountStrategy {
    @Override
    public double calculateFinalPrice(double originalPrice) {
        return originalPrice;
    }
}
