package Class.MultipleInh;

public class SWE implements Office, Desktop {

    public void display() {
        System.out.println("Working on desktop");
    }

    public void work() {
        System.out.println("Working on awesome project");
    }

    public void place() {
        System.out.println("Working at Google");
    }
}
