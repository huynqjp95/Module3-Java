package Session10.exericse3;

import java.util.Scanner;

public class InputData {
    public static String stringInput (Scanner sc, String message) {
        String input = "";
        while (true) {
            System.out.println(message);
            input = sc.nextLine();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Must not be empty !");
        }
    }

    public static int intInput (Scanner sc, String message) {
        String input = "";

        do {
            System.out.println(message);
            input = sc.nextLine();

            try {
                if (input.isEmpty()) {
                    System.out.println("Must not be empty !");
                } else if (Integer.parseInt(input) < 0) {
                    System.out.println("Input value must be greater than 0 !");
                } else {
                    break;
                }
            } catch (Exception e) {
                System.out.println("Must enter a positive integer !");
            }
        } while (true);

        return Integer.parseInt(input);
    }

    public static double doubleInput (Scanner sc, String message) {
        String input = "";

        do {
            System.out.println(message);
            input = sc.nextLine();

            try {
                if (input.isEmpty()) {
                    System.out.println("Must not be empty !");
                } else if (Double.parseDouble(input) < 0) {
                    System.out.println("Input value must be greater than 0 !");
                } else {
                    break;
                }
            } catch (Exception e) {
                System.out.println("Must enter a positive double !");
            }
        } while (true);

        return Double.parseDouble(input);
    }
}

