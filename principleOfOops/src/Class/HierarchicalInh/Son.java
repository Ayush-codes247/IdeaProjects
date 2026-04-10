package Class.HierarchicalInh;

public class Son extends Parent{
    String name;

    public Son(String name) {
        this.name = name;
    }

    public void morals(){
        System.out.println(this.name + " has strong morals attained from parents");
    }
    public void beauty(){
        System.out.println(this.name + " is handsome!");
    }
    public void career(){
        System.out.println(this.name + " is a Data Scientist!");
    }
}
