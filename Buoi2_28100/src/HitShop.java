import model.Product;
import model.Customer;
import model.CartItem;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class HitShop {
    private static final Customer currentCustomer = new Customer("C01", "Linh Nguyễn", "0900000001");
    private static final List<CartItem> cart = new ArrayList<>();

    private static final Product p01 = new Product("P01", "Áo thun", 150000, 20);
    private static final Product p02 = new Product("P02", "Bình nước", 50000, 10);

    static void printMenu() {
        System.out.println("\n=== HITSHOP MENU ===");
        System.out.println("1. Thêm mặt hàng");
        System.out.println("2. Xóa mặt hàng");
        System.out.println("3. Xem giỏ hàng");
        System.out.println("4. Xem tổng tiền");
        System.out.println("0. Thoát");
        System.out.print("Chọn chức năng: ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            printMenu();
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> readAndAddItem(sc);
                    case 2 -> readAndRemoveItem(sc);
                    case 3 -> printItems();
                    case 4 -> System.out.println("Tổng tiền: " + calculateTotal());
                    case 0 -> System.out.println("Kết thúc chương trình. Hẹn gặp lại!");
                    default -> System.out.println("Lựa chọn không hợp lệ.");
                }
            } else {
                System.out.println("Lựa chọn không hợp lệ.");
                sc.nextLine();
            }
        } while (choice != 0);

        sc.close();
    }

    static void addItem(Product product, int quantity) {
        CartItem newItem = new CartItem(product, quantity);
        cart.add(newItem);
        System.out.println("Đã thêm thành công.");
    }

    static void readAndAddItem(Scanner sc) {
        System.out.println("Danh sách sản phẩm:");
        System.out.println(p01.toString());
        System.out.println(p02.toString());

        System.out.print("Nhập mã sản phẩm (P01 hoặc P02): ");
        String productId = sc.nextLine().trim();

        Product selectedProduct = null;
        if (productId.equalsIgnoreCase("P01")) {
            selectedProduct = p01;
        } else if (productId.equalsIgnoreCase("P02")) {
            selectedProduct = p02;
        }

        if (selectedProduct == null) {
            System.out.println("Không tìm thấy sản phẩm.");
            return;
        }

        System.out.print("Nhập số lượng: ");
        int quantity = sc.nextInt();
        sc.nextLine(); // clear buffer

        if (quantity <= 0) {
            System.out.println("Số lượng phải lớn hơn 0.");
            return;
        }

        addItem(selectedProduct, quantity);
    }

    static void removeItem(int index) {
        if (index < 0 || index >= cart.size()) {
            System.out.println("Không tìm thấy mặt hàng.");
            return;
        }
        cart.remove(index);
        System.out.println("Đã xóa mặt hàng.");
    }

    static void readAndRemoveItem(Scanner sc) {
        if (cart.isEmpty()) {
            System.out.println("Không tìm thấy mặt hàng.");
            return;
        }

        System.out.println("--- DANH SÁCH GIỎ HÀNG ---");
        for (int i = 0; i < cart.size(); i++) {
            CartItem item = cart.get(i);
            Product p = item.getProduct();
            System.out.printf("%d. %s | %s | %.1f | SL: %d | Thành tiền: %.1f%n",
                    i + 1, p.getId(), p.getName(), p.getPrice(), item.getQuantity(), item.getTotal());
        }

        System.out.print("Nhập số thứ tự mặt hàng cần xóa: ");
        int number = sc.nextInt();
        sc.nextLine();
        removeItem(number - 1);
    }

    static void printItems() {
        System.out.println("Khách hàng: " + currentCustomer.toString());

        if (cart.isEmpty()) {
            System.out.println("Giỏ hàng đang trống.");
            return;
        }

        for (int i = 0; i < cart.size(); i++) {
            CartItem item = cart.get(i);
            Product p = item.getProduct();
            System.out.printf("%d. %s | %s | %.1f | SL: %d | Thành tiền: %.1f%n",
                    i + 1, p.getId(), p.getName(), p.getPrice(), item.getQuantity(), item.getTotal());
        }
    }

    static double calculateTotal() {
        double total = 0;
        for (CartItem item : cart) {
            total += item.getTotal();
        }
        return total;
    }
}