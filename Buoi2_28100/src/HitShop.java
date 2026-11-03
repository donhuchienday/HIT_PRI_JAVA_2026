import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HitShop {
    static final List<String> names = new ArrayList<>();
    static final List<Double> prices = new ArrayList<>();
    static final List<Integer> quantities = new ArrayList<>();

    static void printMenu() {
        System.out.println("\n=== HITSHOP MENU ===");
        System.out.println("1. Thêm mặt hàng");
        System.out.println("2. Xóa mặt hàng");
        System.out.println("3. Xem giỏ");
        System.out.println("4. Xem tổng tiền");
        System.out.println("5. Tìm kiếm mặt hàng");
        System.out.println("6. Thanh toán (Gồm VAT & Ship)");
        System.out.println("0. Thoát");
        System.out.print("Chọn chức năng: ");
    }

    static void printItems() {
        if (names.isEmpty()) {
            System.out.println("Giỏ hàng đang trống.");
            return;
        }
        System.out.println("--- DANH SÁCH GIỎ HÀNG ---");
        for (int i = 0; i < names.size(); i++) {
            double lineTotal = prices.get(i) * quantities.get(i);
            System.out.printf("%d. %s | Giá: %.1f | SL: %d | Thành tiền: %.1f%n",
                    i + 1, names.get(i), prices.get(i), quantities.get(i), lineTotal);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            printMenu();
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {
                    case 1 -> readAndAddItem(sc);
                    case 2 -> readAndRemoveItem(sc);
                    case 3 -> printItems();
                    case 4 -> System.out.println("Tổng tiền: " + calculateTotal());
                    case 5 -> readAndSearchItem(sc);
                    case 6 -> printCheckout();
                    case 0 -> System.out.println("Kết thúc chương trình. Hẹn gặp lại!");
                    default -> System.out.println("Lựa chọn không hợp lệ. Vui lòng thử lại.");
                }
            } else {
                System.out.println("Vui lòng nhập một số nguyên!");
                sc.nextLine();
            }
        } while (choice != 0);

        sc.close();
    }

    static void addItem(String name, double price, int quantity) {
        names.add(name);
        prices.add(price);
        quantities.add(quantity);
        System.out.println("Đã thêm thành công: " + name);
    }

    static void readAndAddItem(Scanner sc){
        System.out.print("Nhập tên: ");
        String name = sc.nextLine().trim();
        System.out.print("Nhập giá tiền: ");
        double price = sc.nextDouble();
        System.out.print("Nhập số lượng: ");
        int quantity = sc.nextInt();
        sc.nextLine(); // clear buffer

        boolean validItem = !name.isBlank() && price > 0 && quantity > 0;
        if (!validItem) {
            System.out.println("Mặt hàng không hợp lệ (Tên không được để trống, giá và số lượng phải > 0).");
            return;
        }
        addItem(name, price, quantity);
    }

    static void removeItem(int index) {
        if (index < 0 || index >= names.size()) {
            System.out.println("Không tìm thấy mặt hàng ở vị trí này.");
            return;
        }
        String removedName = names.remove(index);
        prices.remove(index);
        quantities.remove(index);
        System.out.println("Đã xóa mặt hàng: " + removedName);
    }

    static void readAndRemoveItem(Scanner sc){
        if(names.isEmpty()){
            System.out.println("Giỏ hàng trống! Không có gì để xóa.");
            return;
        }
        printItems();
        System.out.print("Nhập số thứ tự mặt hàng cần xóa: ");
        int number = sc.nextInt();
        sc.nextLine();
        removeItem(number - 1);
    }

    static void readAndSearchItem(Scanner sc) {
        if(names.isEmpty()){
            System.out.println("Giỏ hàng trống!");
            return;
        }
        System.out.print("Nhập tên mặt hàng cần tìm: ");
        String keyword = sc.nextLine().trim().toLowerCase();
        boolean found = false;

        System.out.println("--- Kết quả tìm kiếm ---");
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).toLowerCase().contains(keyword)) {
                double lineTotal = prices.get(i) * quantities.get(i);
                System.out.printf("%d. %s | Giá: %.1f | SL: %d | Thành tiền: %.1f%n",
                        i + 1, names.get(i), prices.get(i), quantities.get(i), lineTotal);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy mặt hàng nào chứa từ khóa: " + keyword);
        }
    }

    static double calculateTotal() {
        double total = 0;
        for (int i = 0; i < names.size(); i++) {
            total += prices.get(i) * quantities.get(i);
        }
        return total;
    }

    static void printCheckout() {
        double subTotal = calculateTotal();
        if (subTotal == 0) {
            System.out.println("Giỏ hàng trống, không có gì để thanh toán.");
            return;
        }

        double vat = subTotal * 0.1;
        double shippingFee = 30000;
        double finalTotal = subTotal + vat + shippingFee;

        System.out.println("\n=== HÓA ĐƠN CHI TIẾT ===");
        System.out.printf("1. Tổng tiền hàng: %,.1f%n", subTotal);
        System.out.printf("2. Thuế VAT (10%%): %,.1f%n", vat);
        System.out.printf("3. Phí vận chuyển: %,.1f%n", shippingFee);
        System.out.println("------------------------");
        System.out.printf("TỔNG CẦN THANH TOÁN: %,.1f%n", finalTotal);
        System.out.println("========================");
    }
}