package Session13;

import java.util.*;

class Patient {
    String id;
    String fullName;
    int age;
    String diagnosis;

    // Constructor
    public Patient(String id, String fullName, int age, String diagnosis) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    // Phương thức hiển thị thông tin bệnh nhân
    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + fullName + " | Age: " + age + " | Diagnosis: " + diagnosis);
    }
}

public class Bai5 {
    static List<Patient> patients = new ArrayList<>();

    // Tiếp nhận bệnh nhân
    public static void admitPatient(String id, String fullName, int age, String diagnosis) {
        // Kiểm tra ID có bị trùng không
        for (Patient p : patients) {
            if (p.id.equals(id)) {
                System.out.println("Bệnh nhân với ID này đã tồn tại!");
                return;
            }
        }
        patients.add(new Patient(id, fullName, age, diagnosis));
        System.out.println("Tiếp nhận bệnh nhân thành công.");
    }

    // Cập nhật chẩn đoán
    public static void updateDiagnosis(String id, String newDiagnosis) {
        for (Patient p : patients) {
            if (p.id.equals(id)) {
                p.diagnosis = newDiagnosis;
                System.out.println("Chẩn đoán đã được cập nhật.");
                return;
            }
        }
        System.out.println("Bệnh nhân không tìm thấy.");
    }

    // Xuất viện
    public static void dischargePatient(String id) {
        Iterator<Patient> iterator = patients.iterator();
        while (iterator.hasNext()) {
            Patient p = iterator.next();
            if (p.id.equals(id)) {
                iterator.remove();
                System.out.println("Bệnh nhân đã được xuất viện.");
                return;
            }
        }
        System.out.println("Bệnh nhân không tìm thấy.");
    }

    // Sắp xếp theo tuổi và tên
    public static void sortPatients() {
        Collections.sort(patients, new Comparator<Patient>() {
            @Override
            public int compare(Patient p1, Patient p2) {
                // Sắp xếp theo tuổi từ cao đến thấp
                if (p2.age != p1.age) {
                    return p2.age - p1.age;
                }
                // Nếu tuổi bằng nhau, sắp xếp theo tên A-Z
                return p1.fullName.compareTo(p2.fullName);
            }
        });
    }

    // Hiển thị danh sách bệnh nhân
    public static void displayPatients() {
        if (patients.isEmpty()) {
            System.out.println("Không có bệnh nhân nào.");
        } else {
            for (Patient p : patients) {
                p.displayInfo();
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n Hệ thống quản lý hồ sơ bệnh án ");
            System.out.println("1. Tiếp nhận bệnh nhân");
            System.out.println("2. Cập nhật chẩn đoán");
            System.out.println("3. Xuất viện");
            System.out.println("4. Sắp xếp bệnh nhân");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Nhập ID bệnh nhân: ");
                    String id = scanner.nextLine();
                    System.out.print("Nhập tên bệnh nhân: ");
                    String name = scanner.nextLine();
                    System.out.print("Nhập tuổi: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Nhập chẩn đoán: ");
                    String diagnosis = scanner.nextLine();
                    admitPatient(id, name, age, diagnosis);
                    break;
                case 2:
                    System.out.print("Nhập ID bệnh nhân cần cập nhật chẩn đoán: ");
                    id = scanner.nextLine();
                    System.out.print("Nhập chẩn đoán mới: ");
                    diagnosis = scanner.nextLine();
                    updateDiagnosis(id, diagnosis);
                    break;
                case 3:
                    System.out.print("Nhập ID bệnh nhân cần xuất viện: ");
                    id = scanner.nextLine();
                    dischargePatient(id);
                    break;
                case 4:
                    sortPatients();
                    System.out.println("Danh sách bệnh nhân sau khi sắp xếp:");
                    displayPatients();
                    break;
                case 5:
                    System.out.println("Thoát hệ thống.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Chức năng không hợp lệ. Vui lòng chọn lại.");
            }
        }
    }
}
