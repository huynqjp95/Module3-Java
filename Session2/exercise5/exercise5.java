package Session2.exercise5;

import java.util.Scanner;

public class exercise5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n ;
        System.out.print("Nhập tháng muốn kiểm tra: ");
        if (sc.hasNextInt()) {
            n = sc.nextInt();
            switch (n) {
                case 2 :
                    System.out.println("Tháng 2 có 28 hoặc 29 ngày.");
                    break;
                case 1, 3, 5, 7, 8, 10, 12 :
                    System.out.printf("Tháng %d có 31 ngày.",n);
                    break;
                case 4, 6, 9, 11 :
                    System.out.printf("Tháng %d có 30 ngày.",n);
                    break;
                default:
                    System.out.println("Tháng không hợp lệ");
            }
        } else {
            System.out.println("Hãy nhập số nguyên 1-12");
        }
    }
}
