package shoppingcart.iterator;

import shoppingcart.composite.CartItem;
import java.util.List;
import java.util.NoSuchElementException;

public class ShoppingCartIterator implements CartIterator {
    private final List<CartItem> items;
    private int position;

    public ShoppingCartIterator(List<CartItem> items) {
        this.items = items;
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public CartItem next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Không còn phần tử nào trong giỏ hàng.");
        }
        CartItem currentItem = items.get(position);
        position++;
        return currentItem;
    }
}
