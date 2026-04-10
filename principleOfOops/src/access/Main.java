package access;

public class Main {
    public static void main(String[] args) {
        A obj = new A(18 ,"Ayush");
        //Need to do few things
        // 1. Access the data members.
        // 2. Modify the data members.

        //obj.num doesn't work bcoz num is private.

        obj.getNum(); // Works bcoz num is accessible in its own class.

    }
}
