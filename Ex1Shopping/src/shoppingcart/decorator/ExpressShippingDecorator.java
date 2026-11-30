package shoppingcart.decorator;

public class ExpressShippingDecorator extends OrderDecorator {
    private static final double EXPRESS_SHIPPING_FEE = 30_000;

    public ExpressShippingDecorator(OrderComponent wrappedOrder) {
        super(wrappedOrder);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " + Giao hàng hỏa tốc";
    }

    @Override
    public double getCost() {
        return super.getCost() + EXPRESS_SHIPPING_FEE;
    }
}
