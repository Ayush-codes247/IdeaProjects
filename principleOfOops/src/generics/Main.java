package generics;

public class Main {
    public static void main(String[] args) {
        Printer<Cat> cats = new Printer<>(new Cat());
        cats.print();


        Printer<Dog> dogs = new Printer<>(new Dog());
        dogs.print();

        shout("Ayush");
        shout(18);
        shout(new Cat());
    }

    private static <T> void shout(T thingToShout){
        System.out.println(thingToShout + "!!!!");
    }
}
