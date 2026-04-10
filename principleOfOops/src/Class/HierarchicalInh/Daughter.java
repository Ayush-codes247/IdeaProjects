package Class.HierarchicalInh;

public class Daughter extends Parent{
    String name;

    public Daughter(String name) {
        this.name = name;
    }
    @Override
    public void morals(){
        System.out.println(name + " has strong morals attained from parents");
    }
    @Override
    public void beauty(){
        System.out.println(this.name + " is Gorgeous!");
    }
    public void career(){
        System.out.println(this.name + " is a SWE!");
    }
}
