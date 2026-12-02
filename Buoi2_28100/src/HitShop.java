import model.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class HitShop {
    private static final ProductService productService = new ProductServiceImpl();
    private static final OrderService orderService = new OrderServiceImpl();
    private static final Path ORDER_FILE = Path.of("orders.txt");

    static void printMenu() {
        System.out.println("\n=== HITSHOP MENU ===");
        System.out.println("1. Thêm đơn hàng");
        System.out.println("2. Xem danh sách đơn hàng");
        System.out.println("3. Sửa đơn hàng");
        System.out.println("4. Xóa đơn hàng");
        System.out.println("5. Kiểm tra sản phẩm có đắt không");
        System.out.println("6. Thanh toán đơn hàng");
        System.out.println("7. Lưu danh sách đơn hàng ra file");
        System.out.println("8. Đọc danh sách đơn hàng từ file");
        System.out.println("0. Thoát");
        System.out.print("Chọn chức năng: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            printMenu();
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lựa chọn phải là số nguyên.");
                continue;
            }

            switch (choice) {
                case 1 -> addOrder(sc);
                case 2 -> printOrders();
                case 3 -> updateOrder(sc);
                case 4 -> deleteOrder(sc);
                case 5 -> checkExpensive(sc);
                case 6 -> payOrder(sc);
                case 7 -> saveOrdersToFile();
                case 8 -> readOrdersFromFile();
                case 0 -> System.out.println("Kết thúc chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (choice != 0);

        sc.close();
    }

    static void addOrder(Scanner sc) {
        try {
            System.out.print("Nhập mã đơn hàng: ");
            String orderId = sc.nextLine().trim();

            System.out.print("Nhập mã khách hàng: ");
            String customerId = sc.nextLine().trim();
            System.out.print("Nhập tên khách hàng: ");
            String customerName = sc.nextLine().trim();
            System.out.print("Nhập SĐT khách hàng: ");
            String phone = sc.nextLine().trim();
            Customer customer = new Customer(customerId, customerName, phone);

            System.out.println("=== Chọn loại sản phẩm ===");
            System.out.println("1. GeneralProduct - Sản phẩm thông thường");
            System.out.println("2. Book - Sách");
            System.out.println("3. Cake - Bánh");
            System.out.print("Lựa chọn: ");
            int type = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Nhập mã sản phẩm: ");
            String productId = sc.nextLine().trim();
            System.out.print("Nhập tên sản phẩm: ");
            String productName = sc.nextLine().trim();
            System.out.print("Nhập giá: ");
            double price = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Nhập tồn kho: ");
            int stock = Integer.parseInt(sc.nextLine().trim());

            Product product;
            if (type == 1) {
                product = new GeneralProduct(productId, productName, price, stock);
            } else if (type == 2) {
                System.out.print("Nhập tên tác giả: ");
                String author = sc.nextLine().trim();
                product = new Book(productId, productName, price, stock, author);
            } else if (type == 3) {
                System.out.print("Nhập thương hiệu: ");
                String brand = sc.nextLine().trim();
                product = new Cake(productId, productName, price, stock, brand);
            } else {
                throw new IllegalArgumentException("Loại sản phẩm không hợp lệ.");
            }

            productService.addProduct(product);

            System.out.print("Nhập số lượng mua: ");
            int quantity = Integer.parseInt(sc.nextLine().trim());

            Order order = new Order(orderId, customer, product, quantity);
            orderService.addOrder(order);
            System.out.println("Thêm đơn hàng thành công.");
        } catch (NumberFormatException e) {
            System.out.println("Dữ liệu nhập vào phải là số hợp lệ.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void printOrders() {
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("Danh sách đơn hàng đang trống.");
            return;
        }
        for (Order o : orders) {
            System.out.println(o);
        }
    }

    static void updateOrder(Scanner sc) {
        try {
            System.out.print("Nhập mã đơn hàng cần sửa: ");
            String id = sc.nextLine().trim();
            System.out.print("Nhập số lượng mới: ");
            int newQuantity = Integer.parseInt(sc.nextLine().trim());
            orderService.updateOrder(id, newQuantity);
            System.out.println("Cập nhật đơn hàng thành công.");
        } catch (NumberFormatException e) {
            System.out.println("Số lượng phải là số nguyên.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void deleteOrder(Scanner sc) {
        try {
            System.out.print("Nhập mã đơn hàng cần xóa: ");
            String id = sc.nextLine().trim();
            orderService.deleteOrder(id);
            System.out.println("Xóa đơn hàng thành công.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void checkExpensive(Scanner sc) {
        try {
            System.out.print("Nhập mã sản phẩm: ");
            String id = sc.nextLine().trim();
            Product p = productService.findById(id);
            if (p.isExpensive()) {
                System.out.println("Đắt");
            } else {
                System.out.println("Không đắt");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void payOrder(Scanner sc) {
        try {
            System.out.print("Nhập mã đơn hàng cần thanh toán: ");
            String id = sc.nextLine().trim();
            Order order = orderService.findById(id);

            System.out.println("Chọn phương thức thanh toán:");
            System.out.println("1. MoMo");
            System.out.println("2. Ngân hàng");
            System.out.print("Lựa chọn: ");
            int method = Integer.parseInt(sc.nextLine().trim());

            PaymentService paymentService;
            if (method == 1) {
                paymentService = new MoMoPaymentService();
            } else if (method == 2) {
                paymentService = new BankPaymentService();
            } else {
                throw new IllegalArgumentException("Phương thức thanh toán không hợp lệ.");
            }

            paymentService.pay(order.getTotal());
        } catch (NumberFormatException e) {
            System.out.println("Lựa chọn phải là số nguyên.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    static void saveOrdersToFile() {
        List<Order> orders = orderService.getAllOrders();
        try (BufferedWriter writer = Files.newBufferedWriter(ORDER_FILE, StandardCharsets.UTF_8)) {
            for (Order o : orders) {
                writer.write(o.getId() + "|" + o.getCustomer().getId() + "|"
                        + o.getProduct().getId() + "|" + o.getQuantity());
                writer.newLine();
            }
            System.out.println("Lưu danh sách đơn hàng thành công.");
        } catch (IOException e) {
            System.out.println("Không thể ghi file.");
        }
    }

    static void readOrdersFromFile() {
        try (BufferedReader reader = Files.newBufferedReader(ORDER_FILE, StandardCharsets.UTF_8)) {
            String line;
            boolean empty = true;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                empty = false;
            }
            if (empty) {
                System.out.println("File orders.txt đang trống.");
            }
        } catch (NoSuchFileException e) {
            System.out.println("Không tìm thấy file orders.txt.");
        } catch (IOException e) {
            System.out.println("Không thể đọc file.");
        }
    }
}