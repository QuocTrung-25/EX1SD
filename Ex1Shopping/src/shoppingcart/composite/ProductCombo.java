package shoppingcart.composite;

import java.util.ArrayList;
import java.util.List;

public class ProductCombo implements CartItem {
    private final String comboName;
    private final List<CartItem> items;

    public ProductCombo(String comboName) {
        if (comboName == null || comboName.isBlank()) {
            throw new IllegalArgumentException("Tên Combo không được để trống.");
        }
        this.comboName = comboName;
        this.items = new ArrayList<>();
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
    public String getName() {
        return comboName;
    }

    @Override
    public double getPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    @Override
    public void display(String indent) {
        System.out.printf("%s+ [Combo] %s (Tổng combo: %,.0fđ):%n", indent, comboName, getPrice());
        for (CartItem item : items) {
            item.display(indent + "    ");
        }
    }
}
