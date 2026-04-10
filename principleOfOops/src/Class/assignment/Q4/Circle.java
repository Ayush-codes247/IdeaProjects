package Class.assignment.Q4;

public class Circle extends Shape {
    double radius;
    private final double pi = 3.14;
    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void area() {
        double area = pi * radius * radius;
        System.out.println("The area of the circle is " + area + " square units");
    }
}
