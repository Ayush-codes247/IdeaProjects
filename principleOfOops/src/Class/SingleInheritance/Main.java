package Class.SingleInheritance;

public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Animal cat = new Cat();
        cat.sleep();
        animal.eat();

    }
}
