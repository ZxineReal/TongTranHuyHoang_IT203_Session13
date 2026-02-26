package baitap.baitapxuatsac.bai5;

import java.util.*;

public class Main {
    private static ArrayList<Patient> patientList = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        int choice = 0;
        do {
            System.out.println("\n===== QUẢN LÝ BỆNH NHÂN =====");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chẩn đoán");
            System.out.println("3. Xuất viện");
            System.out.println("4. Sắp xếp danh sách");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    updateDiagnosis();
                    break;
                case 3:
                    dischargePatient();
                    break;
                case 4:
                    sortPatients();
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 5);
    }

    private static void addPatient() {
        System.out.print("Nhập ID: ");
        String id = sc.nextLine();

        for (Patient p : patientList) {
            if (p.getId().equals(id)) {
                System.out.println("ID đã tồn tại!");
                return;
            }
        }

        System.out.print("Nhập tên: ");
        String name = sc.nextLine();

        System.out.print("Nhập tuổi: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập chẩn đoán: ");
        String diagnosis = sc.nextLine();

        patientList.add(new Patient(id, name, age, diagnosis));
        System.out.println("Đã thêm bệnh nhân.");
    }

    private static void updateDiagnosis() {
        System.out.print("Nhập ID cần cập nhật: ");
        String id = sc.nextLine();

        for (Patient p : patientList) {
            if (p.getId().equals(id)) {
                System.out.print("Nhập chẩn đoán mới: ");
                String newDiagnosis = sc.nextLine();
                p.setDiagnosis(newDiagnosis);
                System.out.println("Cập nhật thành công.");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân.");
    }

    private static void dischargePatient() {
        System.out.print("Nhập ID cần xuất viện: ");
        String id = sc.nextLine();

        Iterator<Patient> iterator = patientList.iterator();

        while (iterator.hasNext()) {
            Patient p = iterator.next();
            if (p.getId().equals(id)) {
                iterator.remove();
                System.out.println("Đã xuất viện.");
                return;
            }
        }

        System.out.println("Không tìm thấy bệnh nhân.");
    }

    private static void sortPatients() {

        for (int i = 0; i < patientList.size() - 1; i++) {
            for (int j = i + 1; j < patientList.size(); j++) {

                Patient p1 = patientList.get(i);
                Patient p2 = patientList.get(j);

                if (p1.getAge() < p2.getAge()) {
                    patientList.set(i, p2);
                    patientList.set(j, p1);
                }

                else if (p1.getAge() == p2.getAge()) {
                    if (p1.getFullName().compareToIgnoreCase(p2.getFullName()) > 0) {
                        patientList.set(i, p2);
                        patientList.set(j, p1);
                    }
                }
            }
        }

        System.out.println("\n--- DANH SÁCH SAU KHI SẮP XẾP ---");
        for (Patient p : patientList) {
            System.out.println(p);
        }
    }
}
