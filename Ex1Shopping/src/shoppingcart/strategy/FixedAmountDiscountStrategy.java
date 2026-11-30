package shoppingcart.strategy;

public class FixedAmountDiscountStrategy implements DiscountStrategy {
    private final double discountAmount;
    private final double minOrderValue;

    public FixedAmountDiscountStrategy(double discountAmount, double minOrderValue) {
        if (discountAmount < 0 || minOrderValue < 0) {
            throw new IllegalArgumentException("Số tiền giảm và giá trị đơn tối thiểu không được âm.");
        }
        this.discountAmount = discountAmount;
        this.minOrderValue = minOrderValue;
    }

    @Override
    public double applyDiscount(double amount) {
        if (amount >= minOrderValue) {
            return Math.max(0, amount - discountAmount);
        }
        return amount;
    }
}
