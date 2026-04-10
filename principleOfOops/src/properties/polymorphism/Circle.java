package properties.polymorphism;

public class Circle extends Shapes{
    //This will be prioritised when the object of child class is created , and it overrides the function with the same name
    //that is present in parent class.

    @Override // This is annotations.
    void area() {
        System.out.println("Area is pi*r*r");
    }

    void perimeter(){
        System.out.println("Perimeter is 2*pi*r");
    }
}
