package QuanLySanPhamVaDonHang;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private List<Product> products = new ArrayList<>();

    public Order(int orderId) {
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public double calculateTotal() {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public void displayOrder() {
        if (products.isEmpty()) {
            System.out.println("Đơn hàng #" + orderId + " đang trống.");
            return;
        }
        System.out.println("=== Đơn hàng #" + orderId + " ===");
        products.forEach(System.out::println);
        System.out.printf("Tổng tiền: %.2f VND\n", calculateTotal());
        System.out.println("==========================");
    }

    public List<Product> getProducts() {
        return products;
    }
}
