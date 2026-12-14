package SessionTest;

public class Vehicle {
    private String licensePlate;
    private  String brand;
    private int year;
    private double basePrice;

    public Vehicle(){};

    public Vehicle(String licensePlate, String brand, int year, double basePrice) {
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.year = year;
        this.basePrice = basePrice;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    // phuong thuc dispkayInfo()
    public void displayInfor() {
        System.out.println("Hãng xe: " + this.brand);
        System.out.println("Biển số xe: " + this.licensePlate);
        System.out.println("Năm sản xuất: " + this.year);
        System.out.println("Giá gốc: " + this.basePrice);
    }

    // phuong thức calculateRegistrationFee()

    public double calculateRegistrationFee() {
        return basePrice*0.05;
    }

}
