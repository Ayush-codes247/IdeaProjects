package com.ayush.staticExample;

public class Main {
    public static void main(String[] args) {
    Human Ayush = new Human(18 , "Ayush" , 9000000 , false);
    Human Shrey = new Human(18 , "Shrey" , 8000000 , true);
//  Human Amit = new Human(18 , "Amit" , 7000000 , false);
        System.out.println(Human.population);
        fun();
    }
    static void fun(){
        Main obj = new Main();
        obj.greeting();
        // greeting(); gives error
        // fun doesn't depend on object but greeting is an instance method
        // we know instance variables/methods depend on objects.
        // Meaning fun doesn't depend on object than how can greeting() depend on any object....
    }
    void greeting(){
        System.out.println("Heyyy");
    }
}
