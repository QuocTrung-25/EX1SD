package shoppingcart.strategy;

public class PercentageDiscountStrategy implements DiscountStrategy {
    private final double percentage;

    public PercentageDiscountStrategy(double percentage) {
        if (percentage < 0 || percentage > 100) {
            throw new IllegalArgumentException("Phần trăm giảm giá phải từ 0 đến 100.");
        }
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount * (1.0 - percentage / 100.0);
    }
}
