package abstractDemo;

public class Daughter extends Parent{
    @Override
    void career(String name) {
        System.out.println("I am going to be " + name);
    }

    @Override
    void partner(String name, int age) {
        System.out.println("I love " + name + " his age is " + age);
    }
}
