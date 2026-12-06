package Session8.exercise3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Colorable> arr = new ArrayList<>();
        arr.add(new Circle(3.0));
        arr.add(new Rectangle(3,2));
        arr.add(new Square(4,5));
        arr.get(0).setColor("Red");
        arr.get(1).setColor("Blue");
        arr.get(2).setColor("Green");

        System.out.println("Circle color: "+ ((Circle)arr.get(0)).getColor());
        System.out.println("Rectangle color: "+ ((Rectangle)arr.get(1)).getColor());
        System.out.println("Square color: "+ ((Square)arr.get(2)).getColor());

    }
}
