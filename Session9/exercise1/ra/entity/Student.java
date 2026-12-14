package Session9.exercise1.ra.entity;

import java.util.Scanner;

public class Student {
    private String studentId;
    private String name;
    private int age;
    private String major;

    public Student() {
    }

    public Student(String studentId, String name, int age, String major) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.major = major;
    }

    public void inputData (Scanner scanner) {
        System.out.println("---Enter student information ---");
        System.out.print("Enter student ID: ");
        setStudentId(scanner.nextLine());
        System.out.print("Enter student name: ");
        setName(scanner.nextLine());
        System.out.print("Enter student age: ");
        setAge(Integer.parseInt(scanner.nextLine()));
        System.out.print("Enter student major: ");
        setMajor(scanner.nextLine());
    }

    public void displayData () {
        System.out.println("--- Information of student---");
        System.out.println("Student ID: "+this.studentId);
        System.out.println("Name: "+this.name);
        System.out.println("Age: "+this.age);
        System.out.println("Major: "+this.major);

    }


    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
}
