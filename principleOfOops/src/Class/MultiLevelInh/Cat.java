package Class.MultiLevelInh;

public class Cat extends Animal {
    @Override
    public void drink(){
        System.out.println("Cat drink");
    }
    @Override
    public void speak(){
        System.out.println("Meow!");
    }
    public void feature(){
        System.out.println("Cat feature");
    }
}
