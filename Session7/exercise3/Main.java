package Session7.exercise3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Person person1 = new Person();
        Person person2 = new Person();
        System.out.print("Enter the first persion\'s name: ");
        person1.setName(sc.nextLine());
        System.out.print("Enter the first persion\'s age: ");
        person1.setAge(Integer.parseInt(sc.nextLine()));

        System.out.print("Enter the second persion\'s name: ");
        person2.setName(sc.nextLine());
        System.out.print("Enter the second persion\'s age: ");
        person2.setAge(Integer.parseInt(sc.nextLine()));

        if (person1.getAge() > person2.getAge()) {
            System.out.printf("%s is older than %s%n",person1.getName(),person2.getName());
        } else if (person1.getAge() < person2.getAge()){
            System.out.printf("%s is older than %s%n",person2.getName(),person1.getName());
        } else {
            System.out.printf("%s is the same age as %s",person1.getName(),person2.getName());
        }
    }
}
