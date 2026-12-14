package SessionTest;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("79D1-9999","Toyota", 2020,10000,4,"Xăng");
        Motorbike motorbike = new Motorbike("79D1-7777","Yamaha",2019,1000,600);

        // Chứng minh lớp con sử dụng các phương thức/getter

        // sử dụng getter của phương thức cha
        // Biển số xe
        System.out.println("biển số xe của car: "+car.getLicensePlate());
        car.displayInfor();
        System.out.println("Motorbike");
        motorbike.displayInfor();

    }

}
