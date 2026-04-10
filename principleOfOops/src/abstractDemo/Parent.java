package abstractDemo;

public abstract class Parent {
    abstract void career(String name);
    abstract void partner(String name, int age);

    static void greet(){
        System.out.println("Hey Child!");
    }
}
