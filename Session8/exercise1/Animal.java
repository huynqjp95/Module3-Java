package Session8.exercise1;

public class Animal {
    private String name;
    private int age;

    public Animal() {
    };

    public Animal(String name, int age) {
        if (age<1 || name == null || name.isEmpty() ) {
            throw new IllegalArgumentException("The name must not be empty, and the age must be greater than or equal to 1 ");
        }
        this.name = name;
        this.age = age;
    }

    public void displayInfor() {
        System.out.println("Name: "+this.name+", age: "+this.age);
    }

    public void makeSound() {
        System.out.println("Some generic sound");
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
}
