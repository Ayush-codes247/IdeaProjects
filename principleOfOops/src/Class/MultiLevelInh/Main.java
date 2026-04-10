package Class.MultiLevelInh;

public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal();
        Animal animal1 = new Cat();
        Cat cat = new Cat();
        Kitten kitten = new Kitten(1);
        animal.drink();
        animal1.speak();
        cat.feature();
        kitten.speak();
    }
}
