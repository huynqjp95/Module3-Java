package Session13.exercise3.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputData {
    public static String inputString(Scanner sc, String message) {
        String target = "";
        while (true) {
            System.out.println(message);
            target = sc.nextLine();

            if (target.isEmpty()) {
                System.out.println("Không được bỏ trống");
                continue;
            }
            return target;
        }
    }

    public static int inputInt (Scanner sc, String message) {
        String target = "";
        while (true) {
            System.out.println(message);
            target = sc.nextLine();

            if (target.isEmpty()) {
                System.out.println("Không được bỏ trống");
                continue;
            }

            try {
                if (Integer.parseInt(target)<=0) {
                    System.out.println("Nhập số nguyên lớn hơn 0 !");
                    continue;
                }
                return Integer.parseInt(target);
            } catch (NumberFormatException e) {
                System.out.println("Nhập hãy nhập một số nguyên dương !");
            }
        }
    }

    public static LocalDate inputDate(Scanner sc, String message) {
        String target ="";
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String regex = "[0-9]{2}-[0-9]{2}-[0-9]{4}";

        while (true) {
            System.out.println(message);
            target = sc.nextLine();
            if (target.isEmpty()) {
                System.out.println("Không được bỏ trống");
                continue;
            }
            if (!target.matches(regex)) {
                System.out.println("Không đúng định dạng (dd-MM-yyyy) !");
                continue;
            }
            try {
                return LocalDate.parse(target,dtf);
            } catch (DateTimeParseException e){
                System.out.println("Nhập ngày không hợp lệ !!");
            }
        }
    }

}
