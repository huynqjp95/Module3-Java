package Session5.exercise3;

import java.util.Scanner;

public class exercise3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào chuỗi: ");
        String str = sc.nextLine();
        System.out.println(str.replaceAll("[0-9]","*"));
    }
}
