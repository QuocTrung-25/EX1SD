package shoppingcart.decorator;

public abstract class OrderDecorator implements OrderComponent {
    protected final OrderComponent wrappedOrder;

    public OrderDecorator(OrderComponent wrappedOrder) {
        if (wrappedOrder == null) {
            throw new IllegalArgumentException("Đối tượng đơn hàng được bọc không được null.");
        }
        this.wrappedOrder = wrappedOrder;
    }

    @Override
    public String getDescription() {
        return wrappedOrder.getDescription();
    }

    @Override
    public double getCost() {
        return wrappedOrder.getCost();
    }
}
