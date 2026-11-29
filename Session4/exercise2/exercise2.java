package Session4.exercise2;

import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập kích thước mảng: ");
        int arrLength = sc.nextInt();
        System.out.println("Nhập các phần tử mảng:");
        int[] arrNumber = new int[arrLength];
        for (int i = 0; i < arrLength; i++) {
            System.out.printf("arrNumber[%d]: ",i);
            arrNumber[i] = sc.nextInt();
        }
        int sum = 0;
        for (int num : arrNumber) {
            sum +=num;
        }

        System.out.printf("Tổng các phần tử trong mảng là: %d",sum);
    }
}
