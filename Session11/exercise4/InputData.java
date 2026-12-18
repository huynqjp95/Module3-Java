package Session11.exercise4;

import java.util.Scanner;

public class InputData {
    public static String inputString (Scanner sc, String message){
        String target = "";
        while (true) {
            System.out.print(message);
            target = sc.nextLine().trim();
            if (!target.isEmpty()) return target;
            System.out.println("Không được để trống !");
        }
    }

    public static int inputInt (Scanner sc, String message) {
        String target = "";
        while (true) {
            System.out.print(message);
            target = sc.nextLine().trim();
            if (target.isEmpty()) {
                System.out.println("Không được để trống !");
                continue;
            }
            try {
                return Integer.parseInt(target);
            } catch (Exception e) {
                System.out.println("Hãy nhập số nguyên !");
            }
        }
    }

    public static double inputDouble (Scanner sc, String message) {
        String target = "";
        while (true) {
            System.out.print(message);
            target = sc.nextLine().trim();
            if (target.isEmpty()) {
                System.out.println("Không được để trống !");
                continue;
            }
            try {
                return Double.parseDouble(target);
            } catch (Exception e) {
                System.out.println("Hãy nhập số thực double !");
            }
        }
    }
}
