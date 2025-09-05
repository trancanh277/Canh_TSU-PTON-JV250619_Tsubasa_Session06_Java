import java.util.Scanner;
import java.util.regex.Pattern;

public class baitap02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fullname = "";
        String email = "";
        String phone = "";
        String password = "";
        do {
            System.out.println("******************QUẢN LÝ NGƯỜI DÙNG****************\n" +
                    "\n" +
                    "1. Nhập thông tin người dùng\n" +
                    "2. Chuẩn hóa họ tên\n" +
                    "3. Kiểm tra email hợp lệ\n" +
                    "4. Kiểm tra số điện thoại hợp lệ\n" +
                    "5. Kiểm tra mật khẩu hợp lệ\n" +
                    "6. Thoát");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.println("Nhập vào tên người dùng");
                    fullname = sc.nextLine();
                    System.out.println("Nhập vào email");
                    email = sc.nextLine();
                    System.out.println("Nhập vào phone");
                    phone = sc.nextLine();
                    System.out.println("Nhập vào password");
                    password = sc.nextLine();

                    break;
                case 2:
                    String fullnameSpace = fullname.trim().replaceAll("\\s+", " ");
                    String [] arrStr = fullnameSpace.split(" ");
                    String fullNameStandard = "";
                    for (int i = 0; i < arrStr.length; i++) {
                       fullNameStandard += Character.toUpperCase(arrStr[i].charAt(0))+arrStr[i].substring(1).toLowerCase() + " ";
                    }
                    System.out.println("Chuỗi sau khi chuẩn hóa: " + fullNameStandard.trim());
                    break;
                case 3:
                    String emailRegex = "\\w{6,}@\\w{3,}\\.[a-z0-9]{2,3}";
                    if (Pattern.matches(emailRegex, email)) {
                        System.out.println("email hop le");
                    }
                    else {
                        System.err.println("Email khong hop le");
                    }
//
                    break;
                case 4:
                    String phoneRegex = "(090|091|098[\\d]{7})";
                    if (Pattern.matches(phoneRegex, phone)) {
                        System.out.println("phone hop le");
                    }
                    else {
                        System.err.println("Phone khong hop le");
                    }
                    break;
                case 5:
                    String passWordRegex = "(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#?*()])[a-zA-Z0-9!@$%]{8,}";
                    if (Pattern.matches(passWordRegex, password)) {
                        System.out.println("password hop le");
                    }
                    else {
                        System.err.println("Password khong hop le");
                    }
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Nhập từ 1 đến 6");
            }


        } while (true);
    }
}
