package lambdaExpressions;

public class Main {
    public static void main(String[] args) {

        printThing((s) -> System.out.println("Meow" + s));

        Printable lambdaPrintable = (s) -> System.out.println("Meow" + s);

        printThing(lambdaPrintable);
    }

    static void printThing(Printable thing){
        thing.print("!");
    }
}
