package shoppingcart;

import shoppingcart.composite.CartItem;
import shoppingcart.composite.Product;
import shoppingcart.composite.ProductCombo;
import shoppingcart.decorator.BaseOrder;
import shoppingcart.decorator.ExpressShippingDecorator;
import shoppingcart.decorator.GiftWrapDecorator;
import shoppingcart.decorator.OrderComponent;
import shoppingcart.iterator.CartIterator;
import shoppingcart.iterator.ShoppingCart;
import shoppingcart.strategy.FixedAmountDiscountStrategy;
import shoppingcart.strategy.PercentageDiscountStrategy;

public class Main {
    public static void main(String[] args) {
        // 1. Tạo 2 sản phẩm lẻ: Sách Design Patterns (300.000đ), Bút ký (50.000đ)
        CartItem book = new Product("Sách Design Patterns", 300_000);
        CartItem pen = new Product("Bút ký", 50_000);

        // 2. Tạo 1 gói Combo Sinh Viên gồm: Tai nghe (400.000đ) và Chuột (200.000đ)
        ProductCombo studentCombo = new ProductCombo("Combo Sinh Viên");
        studentCombo.addItem(new Product("Tai nghe", 400_000));
        studentCombo.addItem(new Product("Chuột", 200_000));

        // 3. Thêm tất cả vào giỏ hàng, dùng Iterator in chi tiết và tổng tiền gốc (950.000đ)
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(book);
        cart.addItem(pen);
        cart.addItem(studentCombo);

        System.out.println("=== CHI TIẾT GIỎ HÀNG ===");
        CartIterator iterator = cart.createIterator();
        while (iterator.hasNext()) {
            CartItem item = iterator.next();
            item.display("");
        }
        double originalTotal = cart.calculateOriginalTotal();
        System.out.printf("Tổng tiền gốc: %,.0fđ%n%n", originalTotal);

        // 4. Dùng Decorator bọc thêm Gói quà (+20.000đ) và Giao hỏa tốc (+30.000đ) -> 1.000.000đ
        OrderComponent order = new BaseOrder(cart);
        order = new GiftWrapDecorator(order);
        order = new ExpressShippingDecorator(order);

        double totalWithServices = order.getCost();
        System.out.println(" DỊCH VỤ BỔ SUNG ");
        System.out.println("Chi tiết đơn hàng: " + order.getDescription());
        System.out.printf("Tổng tiền sau dịch vụ: %,.0fđ%n%n", totalWithServices);

        // 5. Dùng Strategy áp dụng giảm giá 10% -> 900.000đ, sau đó đổi sang giảm trực tiếp 150.000đ -> 850.000đ
        System.out.println(" THANH TOÁN & KHUYẾN MÃI");
        cart.setDiscountStrategy(new PercentageDiscountStrategy(10));
        double finalAfterPercent = cart.checkout(totalWithServices);
        System.out.printf("Áp dụng giảm giá 10%% -> Thanh toán cuối cùng: %,.0fđ%n", finalAfterPercent);

        cart.setDiscountStrategy(new FixedAmountDiscountStrategy(150_000, 500_000));
        double finalAfterFixed = cart.checkout(totalWithServices);
        System.out.printf("Đổi sang giảm trực tiếp 150.000đ (đơn từ 500.000đ) -> Thanh toán cuối cùng: %,.0fđ%n", finalAfterFixed);
    }
}
