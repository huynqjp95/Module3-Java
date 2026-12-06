package Session7.exercise4;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Student std1 = new Student("Bob", 21, "A1", 7.0);
        Student std2 = new Student("Eve", 20, "A1", 8.0);

        ArrayList<Student> arr = new ArrayList<>();
        arr.add(std1);
        arr.add(std2);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter min score: ");
        double min = sc.nextDouble();
        System.out.print("Enter max score: ");
        double max = sc.nextDouble();

        System.out.printf("List of students who has avgScore between %.1f and %.1f%n",min,max);
        for (Student student : arr) {
            if (student.getAvgScore()>= min && student.getAvgScore()<=max){
                System.out.println(student);
            }
        }

    }
}
