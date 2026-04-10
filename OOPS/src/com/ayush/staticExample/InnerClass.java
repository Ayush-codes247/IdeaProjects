package com.ayush.staticExample;

class Test1 {
    static String name;
    public Test1(String name) {
        Test1.name = name;
    }
}
//outside classes cannot be static
public class InnerClass {
    //This static test class doesn't depend on the objects of InnerClass
    //Meaning the instances of test can be created inside other classes inside InnerClass.
   static class Test{
        String name;
        public Test(String name){
          this.name = name;
        }
   }

    public static void main(String[] args) {
        Test a = new Test("Ayush");
        Test b = new Test("Shrey");

        Test1 c = new Test1("Ayush");
        Test1 d = new Test1("Shrey");

        System.out.println(a.name);
        System.out.println(b.name);

        System.out.println(c.name);
        System.out.println(d.name);
    }
}
