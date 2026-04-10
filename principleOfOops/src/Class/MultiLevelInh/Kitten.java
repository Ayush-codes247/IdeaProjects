package Class.MultiLevelInh;

public class Kitten extends Cat{
    int age = 1;

    public Kitten(int age) {
        this.age = age;
    }

    @Override
    public void drink(){
        System.out.println("Kitten drink");
    }
    @Override
    public void speak() {
        if(age > 2){
            System.out.println("Kitten speak");
        }else {
            System.out.println("Kitten Cant Speak yet!");
        }
    }
    @Override
    public void feature(){
        System.out.println("Kitten feature");
    }
}
