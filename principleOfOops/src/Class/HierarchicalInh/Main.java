package Class.HierarchicalInh;

public class Main {
    public static void main(String[] args) {
        Parent parent = new Parent();
        parent.morals();
        Parent son = new Son("John");
        son.morals();
        Son son1 = new Son("Ayush");
        son1.morals();
        son1.career();
        Daughter daughter = new Daughter("Alex");
        daughter.morals();
        daughter.career();
    }
}
