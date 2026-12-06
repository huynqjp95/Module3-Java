package Session8.exercise1;

public class Dog extends Animal{
    private String breed;

    public Dog (String name,int age,String breed){
        super(name,age);
        this.breed = breed;
    }

    @Override
    public void displayInfor() {
        System.out.println("Name: "+this.getName()+", age: "+this.getAge()+", breed: "+this.breed);
    }

    @Override
    public void makeSound() {
        System.out.println("Woof woof");
    }
}
