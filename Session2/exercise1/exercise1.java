package Session2.exercise1;

import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số cần check: ");
        int input = sc.nextInt();
        if (input == 0) {
            System.out.println("Số không phải chẵn củng không phải lẻ");
        } else if (input % 2 == 0) {
            System.out.printf("Số %d là số chẵn",input);
        } else {
            System.out.printf("Số %d là số lẻ",input);
        }
    }
}
