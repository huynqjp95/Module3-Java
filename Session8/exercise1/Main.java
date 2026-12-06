package Session8.exercise1;

public class Main  {
    public static void main(String[] args) {
        Animal[] arr = new Animal[3];
        arr[0] = new Animal("Animal",99 );
        arr[1] = new Dog("Bobby",2,"Betbull");
        arr[2] = new Cat("Tom", 3,"Blue");

        for (Animal animal : arr) {
            animal.displayInfor();
            animal.makeSound();
        }

    }
}
