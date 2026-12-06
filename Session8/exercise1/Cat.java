package Session8.exercise1;

public class Cat extends Animal{
    private String furColor;
    public Cat (String name, int age, String furColor) {
        super(name,age);
        this.furColor = furColor;
    }

    @Override
    public void displayInfor() {
        System.out.println("Name: "+this.getName()+", age: "+this.getAge()+", furColor: "+this.furColor);

    }

    @Override
    public void makeSound() {
        System.out.println("Meow meow");
    }
}
