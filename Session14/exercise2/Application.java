package Session14.exercise2;

import Session14.exercise2.dao.StudentDao;
import Session14.exercise2.model.Student;

import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {

        StudentDao manager = new StudentDao();

        Student newStudent = new Student(21,"Ngô Quốc Huy",21);
        manager.updateStudent(newStudent);
    }
}
