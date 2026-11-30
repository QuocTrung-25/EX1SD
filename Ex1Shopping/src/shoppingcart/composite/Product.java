package shoppingcart.composite;

public class Product implements CartItem {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống.");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Giá sản phẩm không được âm.");
        }
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void display(String indent) {
        System.out.printf("%s- %s: %,.0fđ%n", indent, name, price);
    }
}
