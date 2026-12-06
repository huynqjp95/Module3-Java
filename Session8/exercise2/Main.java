package Session8.exercise2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vehicle> arrVehicle = new ArrayList<>();
        arrVehicle.add(new Car("Toyota",120));
        arrVehicle.add(new Bike("Yamaha",80));

        for (Vehicle vehicle : arrVehicle) {
            vehicle.star();
            vehicle.displayInfor();
        }
    }
}
