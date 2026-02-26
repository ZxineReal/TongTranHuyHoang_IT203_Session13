package baitap.baitapxuatsac.bai6;

import java.util.*;

public class Main {

    private static List<Medicine> medicineList = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {

        int choice;
        do {
            System.out.println("\n===== MENU KÊ ĐƠN THUỐC =====");
            System.out.println("1. Thêm thuốc");
            System.out.println("2. Điều chỉnh số lượng");
            System.out.println("3. Xóa thuốc");
            System.out.println("4. In hóa đơn");
            System.out.println("5. Tìm thuốc giá rẻ (< 50.000)");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addMedicine(); break;
                case 2: updateQuantity(); break;
                case 3: removeMedicine(); break;
                case 4: printInvoice(); break;
                case 5: findCheapMedicine(); break;
                case 6: System.out.println("Thoát chương trình."); break;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }

    private static void addMedicine() {

        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        for (Medicine m : medicineList) {
            if (m.getDrugId().equals(id)) {
                System.out.print("Thuốc đã tồn tại. Nhập số lượng thêm: ");
                int extraQty = Integer.parseInt(sc.nextLine());
                m.setQuantity(m.getQuantity() + extraQty);
                System.out.println("Đã cộng thêm số lượng.");
                return;
            }
        }

        System.out.print("Nhập tên thuốc: ");
        String name = sc.nextLine();

        System.out.print("Nhập đơn giá: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập số lượng: ");
        int quantity = Integer.parseInt(sc.nextLine());

        medicineList.add(new Medicine(id, name, price, quantity));
        System.out.println("Đã thêm thuốc mới.");
    }

    private static void updateQuantity() {
        System.out.print("Nhập mã thuốc: ");
        String id = sc.nextLine();

        for (Medicine m : medicineList) {
            if (m.getDrugId().equals(id)) {
                System.out.print("Nhập số lượng mới: ");
                int newQty = Integer.parseInt(sc.nextLine());

                if (newQty == 0) {
                    medicineList.remove(m);
                    System.out.println("Đã xóa thuốc khỏi đơn.");
                } else {
                    m.setQuantity(newQty);
                    System.out.println("Đã cập nhật số lượng.");
                }
                return;
            }
        }

        System.out.println("Không tìm thấy thuốc.");
    }

    private static void removeMedicine() {
        System.out.print("Nhập mã thuốc cần xóa: ");
        String id = sc.nextLine();

        Iterator<Medicine> iterator = medicineList.iterator();

        while (iterator.hasNext()) {
            Medicine m = iterator.next();
            if (m.getDrugId().equals(id)) {
                iterator.remove();
                System.out.println("Đã xóa thuốc.");
                return;
            }
        }

        System.out.println("Không tìm thấy thuốc.");
    }

    private static void printInvoice() {

        if (medicineList.isEmpty()) {
            System.out.println("Danh sách thuốc trống.");
            return;
        }

        double total = 0;

        System.out.println("\n===== HÓA ĐƠN =====");
        System.out.printf("%-10s %-20s %-12s %-8s %-12s\n",
                "Mã", "Tên thuốc", "Đơn giá", "SL", "Thành tiền");

        for (Medicine m : medicineList) {
            System.out.println(m);
            total += m.getTotalPrice();
        }

        System.out.println("-----------------------------------------------");
        System.out.printf("TỔNG TIỀN: %.0f VNĐ\n", total);

        medicineList.clear();
        System.out.println("Đơn thuốc đã được làm mới.");
    }

    private static void findCheapMedicine() {

        boolean found = false;

        System.out.println("\nThuốc có giá dưới 50.000:");

        for (Medicine m : medicineList) {
            if (m.getUnitPrice() < 50000) {
                System.out.println(m);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có thuốc giá rẻ.");
        }
    }
}