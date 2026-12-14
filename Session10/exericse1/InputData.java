package Session10.exericse1;

import java.util.Scanner;

public class InputData {
    public static String inputString (Scanner sc,String message) {
        String input = "";

        while (input.isEmpty()) {
            System.out.println(message);
            input = sc.nextLine();
            if (input.isEmpty()){
                System.out.println("Không để được để trống !");
                continue;
            }
        }
        // trả về input
        return input;
    }

    public static int inputInt (Scanner sc,String message) {
        int input;
        while (true) {
            try {
                System.out.println(message);
                input = Integer.parseInt(sc.nextLine());
                return input;
            } catch (Exception e) {
                System.out.println("Hãy nhập vào 1 số nguyên !");
            }
        }
    }

    public static double inputDouble (Scanner sc,String message) {
        double input;
        while (true) {
            try {
                System.out.println(message);
                input = Double.parseDouble(sc.nextLine());
                return input;
            } catch (Exception e) {
                System.out.println("Hãy nhập vào 1 số thực !");
            }
        }
    }

}