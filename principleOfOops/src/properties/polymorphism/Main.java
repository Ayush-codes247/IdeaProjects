package properties.polymorphism;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
    Shapes shape = new Shapes();
//    Triangle triangle = new Triangle();
//    Square square = new Square();
//    Circle circle = new Circle();
        Shapes circle = new Circle();

     circle.area();
//   circle.perimeter gives error even though there is a perimeter method in Circle class because
//   the reference is of type Shapes and shapes doesn't have any perimeter function.
//   So you can only access methods of parent class if you take the reference of parent class, but the methods can be overriden/overrloaded.
    }
}
