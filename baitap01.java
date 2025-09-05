import java.util.Scanner;

public class baitap01 {
    public static void main(String[] args) {
        int currentIndex = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số sinh viên cần quản lí");
        int n = Integer.parseInt(sc.nextLine());
        float[] diem = new float[n];
        do {
            System.out.println("******************QUẢN LÝ ĐIỂM SV****************\n" +
                    "\n" +
                    "1. Nhập danh sách điểm sinh viên\n" +
                    "2. In danh sách điểm\n" +
                    "3. Tính điểm trung bình của các sinh viên\n" +
                    "4. Tìm điểm cao nhất và thấp nhất\n" +
                    "5. Đếm số lượng sinh viên đạt và trượt\n" +
                    "6. Sắp xếp điểm tăng dần\n" +
                    "7. Thống kê số lượng sinh viên giỏi và xuất sắc\n" +
                    "8. Thoát");

            int choise = Integer.parseInt(sc.nextLine());
            switch (choise) {
                case 1:
                    System.out.println("Nhập số sinh viên cần in điểm");
                    int soluong = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < soluong; i++) {
                        System.out.printf("Nhập điểm sinh viên thứ %d\n: ", i + 1);
                        diem[currentIndex] = Float.parseFloat(sc.nextLine());
                        currentIndex++;
                    }
                    break;
                case 2:
                    System.out.println("Danh sách điểm");
                    for (int i = 0; i < currentIndex; i++) {
                        System.out.printf("%.1f\t ", diem[i]);
                    }
                    break;
                case 3:
                    float tongdiem = 0;
                    for (int i = 0; i < currentIndex; i++) {
                        tongdiem += diem[i];
                    }
                    System.out.printf("Điểm trung bình là %.1f\n", tongdiem/currentIndex);
                    break;
                case 4:
                    float maxdiem = diem[0];
                    float mindiem = diem[0];
                    for (int i = 1; i < currentIndex; i++) {
                        if (maxdiem < diem[i]){
                            maxdiem = diem[i];
                        }
                        if (mindiem > diem[i]){
                            mindiem = diem[i];
                        }
                    }
                    System.out.printf("Điếm cao nhất %.1f\n", maxdiem);
                    System.out.printf("Điểm thấp nhất %.1f\n", mindiem);
                    break;
                case 5:
                    int dem = 0;
                    for (int i = 0; i < currentIndex; i++) {
                        if (diem[i] >= 5){
                            dem++;
                        }
                    }
                    System.out.printf("Số sinh viên đạt %d - Số sinh viên trượt %d\n", dem, currentIndex - dem);
                    break;
                case 6:
                    for (int i = 0; i < currentIndex -1; i++) {
                        for (int j = i + 1; j < currentIndex; j++) {
                            if (diem[i] > diem[j]){
                                float temp = diem[i];
                                diem[i] = diem[j];
                                diem[j] = temp;

                            }
                        }
                    }
                    System.out.println("Đã sắp xếp mảng");
                    for(float value : diem){
                        System.out.printf("%.1f\t ", value);
                    }
                    break;
                case 7:
                    int thongke = 0;
                    for (int i = 0; i < currentIndex; i++) {
                        if(diem[i] >= 8)
                            thongke++;
                    }
                    System.out.println("Số học sinh giỏi và xuất sắc: " + thongke);
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.err.println("nhập từ 1 đến 8");
            }


        } while (true);

    }
}
