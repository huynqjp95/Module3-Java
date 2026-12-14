package Session10.exericse1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ManagermentStudent manager = new ManagermentStudent();

        String continueInput;

        do {
            String name = InputData.inputString(sc,"Nhập tên sinh viên");
            int age = InputData.inputInt(sc,"Nhập tuổi sinh viên");
            double avgScore = InputData.inputDouble(sc,"Nhập điểm trung bình");
            System.out.println(name + " "+age);

            Student student = new Student(name,age,avgScore);
            manager.addStudent(student);

            continueInput = InputData.inputString(sc,"Bạn có muốn nhập thêm Student ? (y/n) ");

        } while (continueInput.equalsIgnoreCase("y"));

        System.out.println("Danh sách sinh viên");
        manager.displayStudents();
        sc.close();


    }

}
