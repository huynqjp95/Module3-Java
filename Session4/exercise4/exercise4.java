package Session4.exercise4;

import java.util.Arrays;
import java.util.Scanner;

public class exercise4 {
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

        System.out.println("Mảng trước khi đảo: "+ Arrays.toString(arrNumber));
        reverse(arrNumber);
        System.out.println("Mảng sau khi đảo ngược: "+Arrays.toString(arrNumber));

    }
    public static void reverse (int[] arr) {
        for (int i = 0; i < arr.length/2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length-i-1];
            arr[arr.length-i-1] = temp;
        }
    }
}
