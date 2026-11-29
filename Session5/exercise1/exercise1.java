package Session5.exercise1;

import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào một chuỗi: ");
        String str1 = sc.nextLine();
        System.out.print("Nhập từ cần tìm: ");
        String str2 = sc.nextLine();

        int index = str1.indexOf(str2);
        if (index == -1) {
            System.out.printf("Không tìm thấy từ \"%s\" trong chuỗi%n",str2);
        } else {
            System.out.printf("Từ \"%s\" xuất hiện tại vị trí %d trong chuỗi",str2,index);
        }

    }
}
