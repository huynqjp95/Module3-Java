package Session8.exercise3;

public class Square implements Colorable{
    private double width;
    private double high;
    private String color;

    public Square (double width, double high) {
        this.width = width;
        this.high = high;
    }

    @Override
    public void setColor(String color) {
        this.color = color;
    }
    public String getColor() {
        return color;
    }
}
