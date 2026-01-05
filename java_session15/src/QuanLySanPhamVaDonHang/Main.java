package QuanLySanPhamVaDonHang;

import java.util.*;

public class Main {
    private static List<Product> productList = new ArrayList<>();
    private static Map<String, Order> orderMap = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);
    private static int nextOrderId = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=================== MENU ===================");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn hàng");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.println("===========================================");
            System.out.print("Lựa chọn của bạn: ");

            int choice = safeReadInt();

            try {
                switch (choice) {
                    case 1 -> addProduct();
                    case 2 -> deleteProduct();
                    case 3 -> displayProducts();
                    case 4 -> createOrder();
                    case 5 -> addProductToOrder();
                    case 6 -> displayOrder();
                    case 0 -> {
                        System.out.println("Tạm biệt! Hẹn gặp lại.");
                        return;
                    }
                    default -> System.out.println("Lựa chọn không hợp lệ!");
                }
            } catch (Exception e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }

    private static void addProduct() {
        System.out.print("Nhập ID sản phẩm: ");
        int id = safeReadInt();

        // Kiểm tra trùng ID
        if (productList.stream().anyMatch(p -> p.getId() == id)) {
            System.out.println("Sản phẩm với ID " + id + " đã tồn tại!");
            return;
        }

        System.out.print("Nhập tên sản phẩm: ");
        String name = sc.nextLine();

        System.out.print("Nhập giá sản phẩm: ");
        double price = safeReadDouble();

        try {
            Product product = new Product(id, name, price);
            productList.add(product);
            System.out.println("Thêm sản phẩm thành công!");
        } catch (InvalidPriceException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    private static void deleteProduct() throws ProductNotFoundException {
        System.out.print("Nhập ID sản phẩm cần xóa: ");
        int id = safeReadInt();

        boolean removed = productList.removeIf(p -> p.getId() == id);
        if (!removed) {
            throw new ProductNotFoundException("Không tìm thấy sản phẩm với ID: " + id);
        }
        System.out.println("Xóa sản phẩm thành công!");
    }

    private static void displayProducts() {
        if (productList.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }
        System.out.println("=== DANH SÁCH SẢN PHẨM ===");
        productList.forEach(System.out::println);
        System.out.println("===========================");
    }

    private static void createOrder() {
        String orderCode = "DH" + String.format("%03d", nextOrderId++);
        Order order = new Order(nextOrderId - 1);
        orderMap.put(orderCode, order);
        System.out.println("Tạo đơn hàng thành công! Mã đơn: " + orderCode);
    }

    private static void addProductToOrder() throws OrderNotFoundException, ProductNotFoundException {
        System.out.print("Nhập mã đơn hàng (VD: DH001): ");
        String orderCode = sc.nextLine().trim();

        Order order = orderMap.get(orderCode);
        if (order == null) {
            throw new OrderNotFoundException("Không tìm thấy đơn hàng với mã: " + orderCode);
        }

        System.out.print("Nhập ID sản phẩm cần thêm: ");
        int productId = safeReadInt();

        Product product = productList.stream()
                .filter(p -> p.getId() == productId)
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Không tìm thấy sản phẩm với ID: " + productId));

        order.addProduct(product);
        System.out.println("Thêm sản phẩm vào đơn hàng " + orderCode + " thành công!");
    }

    private static void displayOrder() throws OrderNotFoundException {
        System.out.print("Nhập mã đơn hàng cần xem (VD: DH001): ");
        String orderCode = sc.nextLine().trim();

        Order order = orderMap.get(orderCode);
        if (order == null) {
            throw new OrderNotFoundException("Không tìm thấy đơn hàng với mã: " + orderCode);
        }

        order.displayOrder();
    }

    private static int safeReadInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số nguyên hợp lệ: ");
            }
        }
    }

    private static double safeReadDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Vui lòng nhập số thực hợp lệ: ");
            }
        }
    }
}
