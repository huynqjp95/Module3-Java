package Session8.exercise3;

public class Rectangle implements Colorable{
    private double width;
    private double high;
    private String color;

    public Rectangle(double width, double high) {
        this.high = high;
        this.width = width;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }
    public String getColor() {
        return color;
    }

}
