package Session7.exercise1;

public class Rectangle {
    private double width;
    private double high;

    public Rectangle(){
        this.width = 1;
        this.high = 1;
    }
    public Rectangle (double width, double high) {
        this.width = width;
        this.high = high;
    }

    public double getArea () {
        return this.high*this.width;
    }

    public double getPerimeter () {
        return (this.width+this.high)*2;
    }

    public void display() {
        System.out.printf("Width: %.1f%n",this.width);
        System.out.printf("High: %.1f%n",this.high);
        System.out.printf("Area: %.1f%n",getArea());
        System.out.printf("Perimeter: %.1f%n",getPerimeter());
    }

    public static void main(String[] args) {
        Rectangle rtg = new Rectangle();
        Rectangle rtg2 = new Rectangle(5,3);
        System.out.println("Rectangle 1: ");
        rtg.display();
        System.out.println("Rectangle 2: ");
        rtg2.display();
    }
}
