package Session4.exercise3;

import java.util.Scanner;

public class exercise3 {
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
        bubbleSort(arrNumber);
        System.out.print("Mảng đã xếp giảm dần: ");
        for (int i = 0; i < arrLength; i++) {
            System.out.print(arrNumber[i]+" ");
        }

    }

    public static void bubbleSort(int[] arr) {
        boolean needChange = true;
        for (int i = 0; i < arr.length-1 && needChange ; i++) {
            needChange = false;
            for (int j = 0; j < arr.length-i-1 ; j++) {
                if (arr[j]<arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    needChange = true;
                }
            }
        }
    }
}
