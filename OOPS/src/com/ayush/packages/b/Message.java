package com.ayush.packages.b;

public class Message {
    public static void main(String[] args) {

    }
    //Only public methods can be imported.
    public static void message(){
        System.out.println("Hi, Awesome");
    }
    // using private means this method is only available for this class and cannot be accessed by importing.
    private static void message2(){
        System.out.println("Bye, Awesome");
    }
}
