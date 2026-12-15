package Session10.exericse3;


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ManagerUser manager = new ManagerUser();
        int choice;

        while (true) {
            System.out.println("*** MENU MANAGER USER ***");
            System.out.println("1. ADD USER");
            System.out.println("2. DELETE USER BY EMAIL");
            System.out.println("3. DISPLAY LIST OF USER");
            System.out.println("4. OUT");
            choice = InputData.intInput(sc,"Your choice: ");

            switch (choice) {
                case 1:
                    System.out.println("--- ADD USER ---");
                    String name = InputData.stringInput(sc,"Input user name: ");
                    String email = InputData.stringInput(sc,"Input user email: ");
                    String phone = InputData.stringInput(sc,"Input user Phone number: ");
                    User user = new User(name,email,phone);
                    manager.addUser(user);
                    break;
                case 2:
                    System.out.println("---DELETE USER BY EMAIL ---");
                    String deleteEmail = InputData.stringInput(sc, "Input email user want to delete");
                    manager.deleteUser(deleteEmail);
                    break;
                case 3:
                    System.out.println("--- DISPLAY LIST OF USER ---");
                    manager.displayUsers();
                    break;
                case 4:
                    System.out.println("--- OUT ---");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Your input choice is not correct");
            }

        }
    }
}
