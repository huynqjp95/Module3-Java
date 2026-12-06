package Session8.exercise2;

public class Bike extends Vehicle{

    public Bike(String name, int speed) {
        super(name, speed);
    }

    @Override
    public void displayInfor() {
        System.out.printf("Bike name: %s, speed: %d",this.getName(),this.getSpeed());
    }
}
