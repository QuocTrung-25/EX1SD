package shoppingcart.iterator;

import shoppingcart.composite.CartItem;

public interface CartIterator {
    boolean hasNext();
    CartItem next();
}
