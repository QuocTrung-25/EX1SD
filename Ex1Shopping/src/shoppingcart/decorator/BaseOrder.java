package shoppingcart.decorator;

import shoppingcart.iterator.ShoppingCart;

public class BaseOrder implements OrderComponent {
    private final ShoppingCart cart;

    public BaseOrder(ShoppingCart cart) {
        if (cart == null) {
            throw new IllegalArgumentException("Giỏ hàng không được null.");
        }
        this.cart = cart;
    }

    @Override
    public String getDescription() {
        return "Đơn hàng gốc";
    }

    @Override
    public double getCost() {
        return cart.calculateOriginalTotal();
    }
}
