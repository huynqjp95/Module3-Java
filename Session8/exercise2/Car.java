package Session8.exercise2;

public class Car extends Vehicle{

    public Car(String name, int speed) {
        super(name, speed);
    }

    @Override
    public void displayInfor() {
        System.out.println("Car name: "+this.getName()+", speed: "+this.getSpeed()+" km/h");
    }
}
