package Session14.exercise3.model;

import java.util.Scanner;

public class InputData {
    public static String inputString (Scanner sc, String message) {
        String target = "";
        while (true) {
            System.out.println(message);
            target = sc.nextLine().trim();
            if (target.isEmpty()) {
                System.out.println("Không được để trống !");
            } else {
                return target;
            }
        }
    }
    public static int inputInt (Scanner sc, String message) {
        String target = "";
        while (true) {
            System.out.println(message);
            target = sc.nextLine().trim();
            if (target.isEmpty()) {
                System.out.println("Không được để trống !");
                continue;
            }
            try {
                int value = Integer.parseInt(target);
                if (value>0) {
                    return value;
                }
                System.out.println("Hãy nhập số nguyên > 0 !");
            } catch (NumberFormatException e) {
                System.out.println("Hãy nhập số nguyên > 0 !");
            }
        }
    }
}
