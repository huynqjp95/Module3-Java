package Session2.exercise4;

import java.util.Scanner;

public class exercise4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        do {
            System.out.print("Nhập tuổi của bạn: ");
            if (sc.hasNextInt()){
                n = sc.nextInt();
                if (n <= 0){
                    System.out.println("Vui lòng nhập số nguyên > 0 ");
                }
            } else {
                System.out.println("Vui lòng nhập số nguyên > 0 ");
                sc.nextLine();
            }
        } while (n <= 0);
        System.out.printf("Tuổi của bạn là %d",n);
    }
}
