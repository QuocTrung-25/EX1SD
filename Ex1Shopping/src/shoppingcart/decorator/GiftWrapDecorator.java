package shoppingcart.decorator;

public class GiftWrapDecorator extends OrderDecorator {
    private static final double GIFT_WRAP_FEE = 20_000;

    public GiftWrapDecorator(OrderComponent wrappedOrder) {
        super(wrappedOrder);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Gói quà tặng";
    }

    @Override
    public double getCost() {
        return super.getCost() + GIFT_WRAP_FEE;
    }
}
