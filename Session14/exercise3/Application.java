package Session14.exercise3;

import Session14.exercise3.dao.StudentDao;
import Session14.exercise3.model.Student;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);
        StudentDao manager = new StudentDao();

        manager.deleteStudentByAge(sc);
    }
}
