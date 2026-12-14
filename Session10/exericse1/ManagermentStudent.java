package Session10.exericse1;

import java.util.ArrayList;
import java.util.function.Consumer;

public class ManagermentStudent {
    private ArrayList<Student> arrayListStudent;

    public ManagermentStudent() {
        this.arrayListStudent = new ArrayList<>();
    }

    public void addStudent(Student student) {
        if (student == null){
            System.out.println("Thêm sinh viên thất bại!");
            return;
        }
            this.arrayListStudent.add(student);

    }

    public void displayStudents() {
        this.arrayListStudent.forEach(student -> System.out.println(student.toString()));
    }


}
