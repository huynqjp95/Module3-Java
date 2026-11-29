package Session2.exercise6;

import java.util.Scanner;

public class exercise6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        int sum = 0;
        System.out.print("Nhập số nguyên N: ");
        if (sc.hasNextInt()) {
            n = Math.abs(sc.nextInt());
            while (n > 0) {
                sum += n%10;
                n = n/10;
            }
            System.out.printf("Tổng các chữ số là: %d", sum);
        }
    }
}
