package SessionTest;

public class Car extends Vehicle{
    private int seatCount;
    private String fuelType;


    public Car(String licensePlate, String brand, int year, double basePrice, int seatCount, String fuelType) {
        super(licensePlate, brand, year, basePrice);
        this.seatCount = seatCount;
        this.fuelType = fuelType;
    }

    public void openSunroof() {
        System.out.println("Mở cửa sổ trời !!");
    }

    @Override
    public void displayInfor() {
        super.displayInfor();
        System.out.println("Số ghế: "+ this.seatCount);
        System.out.println("Loại xe: "+ this.fuelType);
    }

}
