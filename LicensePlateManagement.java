

import java.util.*;
import java.util.regex.Pattern;

public class LicensePlateManagement {

    private List<String> licensePlates = new ArrayList<>();

    private static final Pattern PLATE_PATTERN = Pattern.compile("^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$");

    //
    public void addLicensePlate(Scanner scanner) {
        System.out.print("Nhập biển số xe (VD: 30F-123.45): ");
        String plate = scanner.nextLine().trim();
        if (!PLATE_PATTERN.matcher(plate).matches()) {
            System.out.println(" Định dạng không hợp lệ! (Phải là dạng XXY-XXX.XX)");
            return;
        }
        if (licensePlates.contains(plate)) {
            System.out.println(" Biển số đã tồn tại!");
            return;
        }
        licensePlates.add(plate);
        System.out.println(" Thêm biển số thành công!");
    }

    //
    public void displayAll() {
        if (licensePlates.isEmpty()) {
            System.out.println("Danh sách biển số trống!");
            return;
        }
        System.out.println("Danh sách biển số xe:");
        licensePlates.forEach(System.out::println);
    }

    //
    public void searchByPlate(Scanner scanner) {
        System.out.print("Nhập biển số cần tìm: ");
        String plate = scanner.nextLine().trim();
        if (licensePlates.contains(plate)) {
            System.out.println(" Tìm thấy biển số: " + plate);
        } else {
            System.out.println(" Không tìm thấy biển số: " + plate);
        }
    }


    public void searchByProvinceCode(Scanner scanner) {
        System.out.print("Nhập mã tỉnh (VD: 29, 30, 51...): ");
        String code = scanner.nextLine().trim();
        List<String> results = new ArrayList<>();

        for (String plate : licensePlates) {
            if (plate.startsWith(code)) {
                results.add(plate);
            }
        }

        if (results.isEmpty()) {
            System.out.println(" Không có biển số nào thuộc mã tỉnh " + code);
        } else {
            System.out.println(" Danh sách biển số thuộc mã tỉnh " + code + ":");
            results.forEach(System.out::println);
        }
    }


    public void sortAscending() {
        if (licensePlates.isEmpty()) {
            System.out.println("Danh sách trống, không thể sắp xếp!");
            return;
        }
        Collections.sort(licensePlates);
        System.out.println(" Đã sắp xếp danh sách biển số tăng dần!");
        displayAll();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LicensePlateManagement manager = new LicensePlateManagement();

        while (true) {
            System.out.println("\n******************QUẢN LÝ BIỂN SỐ XE****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print(" Lựa chọn của bạn: ");

            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    manager.addLicensePlate(scanner);
                    break;
                case 2:
                    manager.displayAll();
                    break;
                case 3:
                    manager.searchByPlate(scanner);
                    break;
                case 4:
                    manager.searchByProvinceCode(scanner);
                    break;
                case 5:
                    manager.sortAscending();
                    break;
                case 6:
                    System.out.println(" Tạm biệt!");
                    System.exit(0);
                    break;
                default:
                    System.out.println(" Lựa chọn không hợp lệ!");
            }
        }
    }
}

