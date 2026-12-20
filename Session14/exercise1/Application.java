package Session14.exercise1;

import Session14.exercise1.dao.StudentDao;
import Session14.exercise1.model.Student;

import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {

        StudentDao manager = new StudentDao();

        List<Student> students = Arrays.asList(
                new Student(0,"Nguyen Van A",20),
                new Student(0,"Tran Thi B",22),
                new Student(0,"Le Van C",19)
        );

        manager.addStudents(students);
    }
}
