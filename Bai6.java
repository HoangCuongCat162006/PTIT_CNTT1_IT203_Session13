package Session13;

import java.util.*;

class Medicine {
    String drugId;
    String drugName;
    double unitPrice;
    int quantity;

    // Constructor
    public Medicine(String drugId, String drugName, double unitPrice, int quantity) {
        this.drugId = drugId;
        this.drugName = drugName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    // Tính thành tiền
    public double getTotalPrice() {
        return unitPrice * quantity;
    }

    // Hiển thị thông tin thuốc
    public void displayInfo() {
        System.out.println(drugId + "\t\t" + drugName + "\t\t" + unitPrice + "\t\t" + quantity + "\t\t" + getTotalPrice());
    }
}

public class Bai6 {
    static List<Medicine> cart = new ArrayList<>();

    // Thêm thuốc vào đơn
    public static void addMedicine(String drugId, String drugName, double unitPrice, int quantity) {
        // Kiểm tra thuốc có trong đơn chưa
        for (Medicine m : cart) {
            if (m.drugId.equals(drugId)) {
                m.quantity += quantity;  // Cộng thêm số lượng
                System.out.println("Cập nhật số lượng cho thuốc " + drugName);
                return;
            }
        }
        // Nếu thuốc chưa có trong đơn thì thêm mới
        cart.add(new Medicine(drugId, drugName, unitPrice, quantity));
        System.out.println("Thêm thuốc vào đơn thành công!");
    }

    // Điều chỉnh số lượng thuốc
    public static void adjustQuantity(String drugId, int newQuantity) {
        for (Medicine m : cart) {
            if (m.drugId.equals(drugId)) {
                if (newQuantity == 0) {
                    cart.remove(m); // Xóa thuốc nếu số lượng là 0
                    System.out.println("Thuốc " + m.drugName + " đã được xóa khỏi đơn.");
                } else {
                    m.quantity = newQuantity;
                    System.out.println("Cập nhật số lượng cho thuốc " + m.drugName);
                }
                return;
            }
        }
        System.out.println("Thuốc không tìm thấy trong đơn.");
    }

    // Xóa thuốc khỏi đơn
    public static void removeMedicine(String drugId) {
        Iterator<Medicine> iterator = cart.iterator();
        while (iterator.hasNext()) {
            Medicine m = iterator.next();
            if (m.drugId.equals(drugId)) {
                iterator.remove();
                System.out.println("Thuốc " + m.drugName + " đã được xóa khỏi đơn.");
                return;
            }
        }
        System.out.println("Thuốc không tìm thấy trong đơn.");
    }

    // In hóa đơn
    public static void printInvoice() {
        if (cart.isEmpty()) {
            System.out.println("Giỏ hàng trống!");
            return;
        }

        System.out.println("\n--- Hóa Đơn ---");
        System.out.println("Mã thuốc\tTên thuốc\tĐơn giá\t\tSố lượng\tThành tiền");

        double totalAmount = 0;
        for (Medicine m : cart) {
            m.displayInfo();
            totalAmount += m.getTotalPrice();
        }

        System.out.println("\nTổng tiền: " + totalAmount);
        cart.clear();  // Xóa tất cả các thuốc sau khi in hóa đơn
        System.out.println("Đơn thuốc đã được xóa sau khi in hóa đơn.");
    }

    // Tìm thuốc giá rẻ (dưới 50,000 VND)
    public static void findCheapMedicines() {
        System.out.println("\n--- Thuốc giá rẻ ---");
        boolean found = false;
        for (Medicine m : cart) {
            if (m.unitPrice < 50000) {
                System.out.println(m.drugName + " - " + m.unitPrice + " VND");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có thuốc nào giá rẻ.");
        }
    }

    // Hiển thị menu
    public static void displayMenu() {
        System.out.println("\n--- Chương Trình Quản Lý Đơn Thuốc ---");
        System.out.println("1. Thêm thuốc vào đơn");
        System.out.println("2. Điều chỉnh số lượng thuốc");
        System.out.println("3. Xóa thuốc khỏi đơn");
        System.out.println("4. In hóa đơn");
        System.out.println("5. Tìm thuốc giá rẻ");
        System.out.println("6. Thoát");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            displayMenu();
            System.out.print("Chọn chức năng: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập mã thuốc: ");
                    String drugId = scanner.nextLine();
                    System.out.print("Nhập tên thuốc: ");
                    String drugName = scanner.nextLine();
                    System.out.print("Nhập đơn giá: ");
                    double unitPrice = scanner.nextDouble();
                    System.out.print("Nhập số lượng: ");
                    int quantity = scanner.nextInt();
                    addMedicine(drugId, drugName, unitPrice, quantity);
                    break;
                case 2:
                    System.out.print("Nhập mã thuốc: ");
                    drugId = scanner.nextLine();
                    System.out.print("Nhập số lượng mới: ");
                    quantity = scanner.nextInt();
                    adjustQuantity(drugId, quantity);
                    break;
                case 3:
                    System.out.print("Nhập mã thuốc cần xóa: ");
                    drugId = scanner.nextLine();
                    removeMedicine(drugId);
                    break;
                case 4:
                    printInvoice();
                    break;
                case 5:
                    findCheapMedicines();
                    break;
                case 6:
                    System.out.println("Thoát chương trình.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại.");
            }
        }
    }
}