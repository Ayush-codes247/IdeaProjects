package com.ayush.staticExample;

public class StaticBlock {
    static int a = 5;
    static int b;
    //b = a*5; cannot be done as they are static
    //will only run once when the class is loaded for the first time i.e. when the first object is created.
    static{
        System.out.println("I am inside static block");
        b = a * 5;
    }

    public static void main(String[] args) {
        StaticBlock obj = new StaticBlock();
        System.out.println(StaticBlock.a + " " + StaticBlock.b);

        StaticBlock.b += 3;
        StaticBlock obj1 = new StaticBlock();
        System.out.println(obj1.a + " " + obj1.b);

        StaticBlock.b += 3;
        StaticBlock obj2 = new StaticBlock();
        System.out.println(obj2.a + " " + obj2.b);
    }
}
