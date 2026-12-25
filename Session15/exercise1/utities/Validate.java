package Session15.exercise1.utities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Validate {

    private static final DateTimeFormatter DTFM = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static String validateString(Scanner sc, String message) {
        while (true) {
            System.out.println(message);
            String input = sc.nextLine();
            if (input.isEmpty()) {
                System.out.println("Khống được để trống !");
                continue;
            }
            return input;
        }
    }
    public static float validateFloat(Scanner sc, String message) {
        while (true) {
            System.out.println(message);
            String input = sc.nextLine();
            if (input.isEmpty()) {
                System.out.println("Khống được để trống !");
                continue;
            }
            try {
                float value = Float.parseFloat(input);
                if (value<=0){
                    System.out.println("Hãy nhập giá trị lớn hơn 0 !");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Hãy nhập số thực !");
            }
        }
    }

    public static int validateInt(Scanner sc, String message) {
        while (true) {
            System.out.println(message);
            String input = sc.nextLine();
            if (input.isEmpty()) {
                System.out.println("Khống được để trống !");
                continue;
            }
            try {
                int value = Integer.parseInt(input);
                if (value<=0){
                    System.out.println("Hãy nhập giá trị lớn hơn 0 !");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Hãy nhập số nguyên !");
            }
        }
    }

    public static LocalDate validateDate(Scanner sc, String message) {
        while (true) {
            System.out.println(message);
            String input = sc.nextLine();
            if (input.isEmpty()) {
                System.out.println("Khống được để trống !");
                continue;
            }
            try {
                return LocalDate.parse(input,DTFM);
            } catch (Exception e) {
                System.out.println("Hãy nhập đúng định dạng (yyyy-MM-dd)");
            }

        }
    }
    public static boolean validateBit(Scanner sc, String message){
        while (true) {
            System.out.println(message);
            String input =sc.nextLine();
            if (input.isEmpty()) {
                System.out.println("Khống được để trống !");
                continue;
            }
            try {
                int value = Integer.parseInt(input);
                if (value == 0) {
                    return false;
                } else if (value == 1) {
                    return true;
                } else {
                    System.out.println("Nhập 1 hoặc 0");
                }
            } catch (NumberFormatException e) {
                System.out.println("Hãy nhập 1 hoặc 0 !");
            }
        }
    }

}
