package com.ayush.introduction;

public class wrapper {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        //Integer num = new Integer(45);
        Integer num1 = 18;
        Integer num2 = 45;
        //num is an object not any primitive data type
        swap(a,b);
        //No change because there is no pass by reference in java
        swap(num1 , num2);
        //No change because of final keyword in the Integer class definition
        //'final' keyword makes so that the content cannot be modified.
        // Convention for 'final' is that the variable after it should be in all caps.
        //'final' variables must be initialised.
        System.out.println(a + " " + b);
        System.out.println(num1 + " " + num2);
    }

    static void swap(int a , int b){
        int temp = a;
        a = b;
        b = temp;
    }

    static void swap(Integer a , Integer b){
        Integer temp = a;
        a = b;
        b = temp;
    }
}
