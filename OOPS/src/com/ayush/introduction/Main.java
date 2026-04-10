package com.ayush.introduction;

public class Main {
    public void main(String[] args) {
        //Store 5 roll nos
        int[] arr = new int[5];

        //Store 5  names
        String[] names = new String[5];

        //Store data of 5 students : {roll n0 , names , marks}
        int[] r = new int[5];
        String[] n = new String[5];
        int[] f = new int[5];
        //The above defines one property of any student but not the entire student alone.
        // We use class to create our own data type.
        Student[] students = new Student[5];

        Student Ayush; // Declaring the reference to an object. Object is not yet created.
        Ayush = new Student(15 , "RED24" , 99.2f);

        Student Shrey = new Student(18 , "ShreyGupta" , 99.3f);
//        Shrey.rollno = 3;
//        Shrey.name = "Shrey";
//        Shrey.marks = 23.5f;
//        System.out.println(Ayush.rollno);
//        System.out.println(Ayush.name);
//        System.out.println(Ayush.marks);
//
//        System.out.println(Shrey.rollno);
//        System.out.println(Shrey.name);
//        System.out.println(Shrey.marks);
//
//        Student Tej = new Student(Ayush);
//        System.out.println(Tej.rollno);
//        System.out.println(Tej.name);
//        System.out.println(Tej.marks);
//        Ayush.changeName("CHESSMAN");
//        Ayush.greeting();
//        Shrey.greeting();
        Student random = new Student();
        System.out.println(random.name);

    }



    class Student {
        int rollno;
        String name;
        float marks = 90.0f;

        void greeting(){
            System.out.println("Hello my name is " + name);
        }

        void changeName(String newName){
            name = newName;
        }
    //Constructor
        // this keyword is basically a placeholder for your reference variable(object name).
        Student(){
            //Calling a contructor inside a constructor
            //Internally : new student(1 , "Default name" , 100.0f)
            this(1 , "Default name" , 100.0f);
        }
        //Constructor overloading : multiple constructors made and only one is called depending on the nature of the call.

        //Here 'this' will be replaced by any reference variable.
        Student(int rno , String name , float marks){
            rollno = rno;
            this.name = name;
            this.marks = marks;
        }
        //Passing object inside the constructor
        // Here this is replaced by the reference variable(Tej) and other is replaced by the varibale passed as argument(Ayush)
        Student(Student other){
            this.rollno = other.rollno;
            this.name = other.name;
            this.marks = other.marks;
        }

    }
}
