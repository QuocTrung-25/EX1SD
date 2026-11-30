package shoppingcart.decorator;

public class InsuranceDecorator extends OrderDecorator {
    private static final double INSURANCE_FEE = 50_000;

    public InsuranceDecorator(OrderComponent wrappedOrder) {
        super(wrappedOrder);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Bảo hiểm rơi vỡ";
    }

    @Override
    public double getCost() {
        return super.getCost() + INSURANCE_FEE;
    }
}
