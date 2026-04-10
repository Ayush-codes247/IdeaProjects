package Class.assignment.Q2;

public class Rectangle {
    private final int length;
    private final int breadth;

    public Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public Rectangle() {
        this.length = 1;
        this.breadth = 1;
    }
    public void calcArea(){
        int area = this.length * this.breadth;
        System.out.println("The area of the rectangle is " + area + " square units.");
    }
}
