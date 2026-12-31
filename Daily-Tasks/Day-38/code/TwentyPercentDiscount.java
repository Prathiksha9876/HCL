public class TwentyPercentDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) { return amount - (amount * 0.20); }
}
