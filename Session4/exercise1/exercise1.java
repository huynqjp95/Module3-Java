package Session4.exercise1;

import java.sql.Array;
import java.util.Scanner;

public class exercise1 {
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

        System.out.print("Mảng chưa sắp xếp: ");
        for (int i = 0; i < arrLength; i++) {
            System.out.print(arrNumber[i]+" ");
        }
        System.out.println();
        selectionSort(arrNumber);
        System.out.print("Mảng đã xếp giảm dần: ");
        for (int i = 0; i < arrLength; i++) {
            System.out.print(arrNumber[i]+" ");
        }
        System.out.println();
        System.out.printf("Phần tử lớn nhất trong mảng là : %d",arrNumber[0]);
        
    }
    public static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length-1; i++) {
            int max = arr[i];
            int indexMin = i;

            for (int j = i+1; j < arr.length ; j++) {
                if (max < arr[j]) {
                    max = arr[j];
                    indexMin = j;
                }
            }
            // tìm được max và index của max sau vòng for j

            arr[indexMin] = arr[i];
            arr[i] = max;
            // đổi chổ cho giá trị min lên đầu arr

        }
    }
}
