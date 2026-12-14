package Session9.exercise1.ra.presentation;

import Session9.exercise1.ra.entity.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean isStop = false;
        int select;

        ArrayList<Student> arrayListStudent = new ArrayList<>();

        while (!isStop) {
            displayMenu();
            select = Integer.parseInt(sc.nextLine());

            // switch case
            switch (select) {
                case 1:
                    if (arrayListStudent.isEmpty()) {
                        System.out.println("List of students is empty");
                    } else {
                        System.out.println("List of students");
                        for (Student student : arrayListStudent) {
                            student.displayData();
                        }
                    }
                    break;

                case 2:
                    System.out.println("--- Add student ---");
                    boolean isContinue = true;
                    do {
                        Student newStudent = new Student();
                        newStudent.inputData(sc);
                        arrayListStudent.add(newStudent);
                        System.out.println("Enter y for continue add student");

                        String selectContinue = sc.nextLine();
                        if (!selectContinue.equals("y") ) {
                            isContinue = false;
                        }
                    } while (isContinue);
                    break;

                case 3:
                    System.out.println("--- Update information of studentID ---");
                    System.out.print("Input studentID: ");
                    String studentId = sc.nextLine();

                    boolean isSuccess = false;
                    for (Student student : arrayListStudent) {
                        if (student.getStudentId().equals(studentId)){
                            student.inputData(sc);
                            isSuccess = true;
                            break;
                        }
                    }

                    if (isSuccess) {
                        System.out.println("Update is successful");
                    } else {
                        System.out.println("StudentId is not exist !");
                    }

                    break;

                case 4:
                    System.out.println("--- Delete student by studentID ---");
                    System.out.print("Input studentID: ");
                    String deleteId = sc.nextLine();

                    boolean deleteSuccess = false;
                    for (Student student : arrayListStudent) {
                        if (student.getStudentId().equals(deleteId)){
                            arrayListStudent.remove(student);
                            deleteSuccess = true;
                            break;
                        }
                    }

                    if (deleteSuccess) {
                        System.out.println("Delete is successful");
                    } else {
                        System.out.println("StudentId is not exist !");
                    }

                    break;

                case 5:
                    System.out.println("---Search student by name ---");
                    System.out.print("Input student name: ");
                    String searchName = sc.nextLine();

                    boolean searchSuccess = false;
                    for (Student student : arrayListStudent) {
                        if (student.getName().contains(searchName)){
                            student.displayData();
                            searchSuccess = true;
                            break;
                        }
                    }

                    if (searchSuccess) {
                        System.out.println("Search is successful");
                    } else {
                        System.out.println("StudentId is not exist !");
                    }
                    break;

                case 6:
                    isStop = true;
                    System.out.println("OUT !");
                    break;

                default:
                    System.err.println("Selection is not correct");
            }

        }
    }

    static void displayMenu() {
        System.out.println("*** STUDENT MANAGEMENT ***");
        System.out.println("1. Display the list of the student");
        System.out.println("2. Add student");
        System.out.println("3. Update information of student by studentId");
        System.out.println("4. Delete student by studentId");
        System.out.println("5. Search student by name");
        System.out.println("6. Out");
        System.out.println("Enter your selection: ");
    }

}
