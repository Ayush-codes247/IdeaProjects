package access;

public class ObjectDemo {

    int num;
    float gpa;

    public ObjectDemo(int num , float gpa) {
        this.num = num;
        this.gpa = gpa;
    }

    @Override
    public int hashCode() {
//        return super.hashCode();  // It gives a number representation of an object.
        return num;
    }

    @Override
    public boolean equals(Object obj) {
        return this.num == ((ObjectDemo)obj).num;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public static void main(String[] args) {
        ObjectDemo obj1 = new ObjectDemo(34 , 9.8f);
        ObjectDemo obj2 = new ObjectDemo(34 , 10.0f);

        if(obj1 == obj2){ // This compares whether both variables are pointing to the same object or not.
            System.out.println("obj1 is equal to obj2");
        }

        if(obj1.equals(obj2)){ // This compares the content of both objects.
            System.out.println("obj1 is equal to obj2");
        }


//        System.out.println(obj.hashCode());
//        System.out.println(obj2.hashCode());


    }
}
