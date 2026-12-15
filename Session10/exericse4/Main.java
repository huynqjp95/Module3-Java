package Session10.exericse4;

import Session10.exericse3.InputData;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AttendanceManager manager = new AttendanceManager();
        int choice;

        while (true) {
            System.out.println("*** MEMU MANAGER COUNT *** ");
            System.out.println("1. ADD STUDENT");
            System.out.println("2. UPDATE STUDENT");
            System.out.println("3. DELETE STUDENT");
            System.out.println("4. DISPLAY LIST STUDENTS");
            System.out.println("5. OUT");

            choice = InputData.intInput(sc, "Input your choice: ");

            switch (choice) {
                case 1:
                    System.out.println("--- ADD STUDENT ---");
                    int id = InputData.intInput(sc,"Input student ID: ");
                    String name = InputData.stringInput(sc,"Input student name: ");
                    int age = InputData.intInput(sc, "Input student age: ");
                    Student student = new Student(id,name,age);
                    manager.add(student);
                    break;
                case 2:
                    System.out.println("--- UPDATE STUDENT ---");
                    manager.display();
                    if (manager.isEmpty()) break;
                    int updateId = InputData.intInput(sc, "Input id to update: ");
                    int indexUpdate = -1;
                    for (int i=0;i<manager.getArrayList().size();i++) {
                        if (manager.getArrayList().get(i).getId()==updateId){
                            indexUpdate = i;
                            break;
                        }
                    }
                    if (indexUpdate == -1){
                        System.out.println("Not exist the student in list");
                    } else {
                        String updateName = InputData.stringInput(sc,"Input student name want to change:");
                        Student newStudent = new Student(updateId,updateName,manager.getArrayList().get(indexUpdate).getAge());
                        manager.update(indexUpdate,newStudent);
                    }
                    break;
                case 3:
                    System.out.println("--- DELETE STUDENT ---");
                    manager.display();
                    if (manager.isEmpty()) break;
                    int deleteId = InputData.intInput(sc, "Input student ID to delete: ");
                    int deleteIndex = -1;
                    for (int i = 0; i < manager.getArrayList().size(); i++) {
                        if (manager.getArrayList().get(i).getId() == deleteId) {
                            deleteIndex = i;
                            break;
                        }
                    }
                    manager.delete(deleteIndex);
                    break;
                case 4:
                    System.out.println("--- SHOW LIST OF STUDENT ---");
                    manager.display();
                    break;
                case 5:
                    System.out.println("--- OUT ---");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Input choice is not correct ");
            }
        }
    }
}
