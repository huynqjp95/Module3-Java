package Session13.exercise2;

import Session13.exercise2.model.InputData;
import Session13.exercise2.dao.studentDAO;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studentDAO manager = new studentDAO();
        int choice;

        while (true) {
            // hiển thị menu
            System.out.println("--- Menu ----\n" +
                    "1.Hiển thị danh sách sinh viên.\n" +
                    "2.Thêm mới sinh viên.\n" +
                    "3.Sửa sinh viên.\n" +
                    "4.Xóa sinh viên.\n" +
                    "5.Tìm kiếm sinh viên.\n" +
                    "6.Thoát.");
            choice = InputData.inputInt(sc, "Nhập lựa chọn của bản:");

            switch (choice) {
                case 1:
                    System.out.println("--- Hiển thị danh sách sinh viên ---");
                    manager.displayStudents();
                    break;
                case 2:
                    System.out.println("--- Thêm mới sinh viên ---");
                    manager.addStudent(sc);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    System.out.println("Thoát chương trình");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không phù hợp !");
            }
        }

    }
}
