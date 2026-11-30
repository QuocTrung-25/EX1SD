package shoppingcart.iterator;

import shoppingcart.composite.CartItem;
import shoppingcart.strategy.DiscountStrategy;
import shoppingcart.strategy.NoDiscountStrategy;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart implements CartCollection {
    private final List<CartItem> items;
    private DiscountStrategy discountStrategy;

    public ShoppingCart() {
        this.items = new ArrayList<>();
        this.discountStrategy = new NoDiscountStrategy();
    }

    public void addItem(CartItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    @Override
    public CartIterator createIterator() {
        return new ShoppingCartIterator(items);
    }

    public double calculateOriginalTotal() {
        double total = 0;
        CartIterator iterator = createIterator();
        while (iterator.hasNext()) {
            total += iterator.next().getPrice();
        }
        return total;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        if (discountStrategy == null) {
            throw new IllegalArgumentException("Chiến lược giảm giá không được null.");
        }
        this.discountStrategy = discountStrategy;
    }

    public double checkout(double orderAmount) {
        return discountStrategy.applyDiscount(orderAmount);
    }
}
