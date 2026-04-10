package abstractDemo;

public class Main {
    public static void main(String[] args) {
        Son son = new Son();
        son.career("Data Analyst");
        son.partner("..." , 22);

        Daughter daughter = new Daughter();

        daughter.career("Doctor");
        daughter.partner("XYZ" , 24);

        Parent.greet();
    }
}
