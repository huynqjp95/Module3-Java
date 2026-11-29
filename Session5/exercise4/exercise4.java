package Session5.exercise4;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class exercise4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input email: ");
        String email = sc.nextLine();


        String regex = "^[\\w.]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$"; // \\w đã bao gồm _
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);

        System.out.println(matcher.matches()? "Email hợp lệ": "Email không hợp lệ");

    }
}
