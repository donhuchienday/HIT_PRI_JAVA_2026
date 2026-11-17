import model.Product;
import model.Book;
import model.Cake;
import model.Customer;
import model.CartItem;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class HitShop {
    private static final Customer currentCustomer = new Customer("C01", "Linh Nguyễn", "0900000001");
    private static final List<CartItem> cart = new ArrayList<>();
    private static final List<Product> products = new ArrayList<>();

    static void printMenu() {
        System.out.println("\n=== HITSHOP MENU ===");
        System.out.println("1. Thêm mặt hàng");
        System.out.println("2. Xóa mặt hàng");
        System.out.println("3. Xem giỏ hàng");
        System.out.println("4. Xem tổng tiền");
        System.out.println("5. Kiểm tra sản phẩm có đắt không");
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
                    case 5 -> checkExpensive(sc);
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
        System.out.println("=== Chọn loại sản phẩm ===");
        System.out.println("1. Product - Sản phẩm thông thường");
        System.out.println("2. Book - Sách");
        System.out.println("3. Cake - Bánh");
        System.out.print("Lựa chọn: ");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập mã sản phẩm: ");
        String id = sc.nextLine().trim();
        System.out.print("Nhập tên sản phẩm: ");
        String name = sc.nextLine().trim();
        System.out.print("Nhập giá: ");
        double price = sc.nextDouble();
        System.out.print("Nhập tồn kho: ");
        int stock = sc.nextInt();
        sc.nextLine();

        Product selectedProduct = null;

        if (type == 1) {
            selectedProduct = new Product(id, name, price, stock);
        } else if (type == 2) {
            System.out.print("Nhập tên tác giả: ");
            String author = sc.nextLine().trim();
            selectedProduct = new Book(id, name, price, stock, author);
        } else if (type == 3) {
            System.out.print("Nhập thương hiệu: ");
            String brand = sc.nextLine().trim();
            selectedProduct = new Cake(id, name, price, stock, brand);
        } else {
            System.out.println("Loại sản phẩm không hợp lệ.");
            return;
        }

        products.add(selectedProduct);

        System.out.print("Nhập số lượng: ");
        int quantity = sc.nextInt();
        sc.nextLine();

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

    static void checkExpensive(Scanner sc) {
        System.out.print("Nhập ID sản phẩm: ");
        String id = sc.nextLine().trim();
        boolean found = false;

        for (Product p : products) {
            if (p.getId().equals(id)) {
                found = true;
                if (p.isExpensive()) {
                    System.out.println("Đắt");
                } else {
                    System.out.println("Không đắt");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy sản phẩm");
        }
    }
}