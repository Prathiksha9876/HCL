public class TenPercentDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double amount) { return amount - (amount * 0.10); }
}
