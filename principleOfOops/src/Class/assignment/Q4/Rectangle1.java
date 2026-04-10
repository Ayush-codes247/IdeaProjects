package Class.assignment.Q4;

public class Rectangle1 extends Shape {
    private final double length;
    private final double width;

    public Rectangle1(double length, double width) {
        this.length = length;
        this.width = width;
    }

    void area() {
        double area = length * width;
        System.out.println("The area of the rectangle is " + area + " square units");
    }
}
