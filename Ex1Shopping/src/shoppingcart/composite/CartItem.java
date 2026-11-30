package shoppingcart.composite;

public interface CartItem {
    String getName();
    double getPrice();
    void display(String indent);
}
