package Class.SingleInheritance;

public class Cat extends Animal {
    @Override
    public void eat() {
        System.out.println("Cat eat");
    }
    @Override
    public void sleep() {
        System.out.println("Cat sleep");
    }
}
