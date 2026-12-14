package SessionTest;

public class Motorbike extends Vehicle{
    private int engineCapacity;

    public Motorbike(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    public Motorbike(String licensePlate, String brand, int year, double basePrice, int engineCapacity) {
        super(licensePlate, brand, year, basePrice);
        this.engineCapacity = engineCapacity;
    }

    @Override
    public void displayInfor() {
        super.displayInfor();
        System.out.println("Phân khối động cơ: "+this.engineCapacity+" cc");
    }

    public void kickStart(){
        System.out.println("Khởi động xe !! quịn quịn ");
    }
}
