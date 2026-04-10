package Class.Hybrid;

public class Son implements Mother, Father {
    int age;

    public Son(int age) {
        this.age = age;
    }

    public void age() {
        System.out.println("My age is: " + this.age);
    }

    public void dna() {

        System.out.print("I Have ");
        fatherDna();
        System.out.print(" And ");
        motherDna();
    }

    public void fatherDna() {
        System.out.print("Father Dna");
    }

    public void motherDna() {
        System.out.println("Mother Dna");
    }
}
