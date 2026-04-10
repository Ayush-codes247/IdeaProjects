package lambdaExpressions;



public class Cat implements Printable {
    String name;
    int age;


    @Override
    public void print(String suffix) {
        System.out.println("Meow");
    }
}
