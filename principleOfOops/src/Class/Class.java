package Class;

import java.util.Scanner;

public class Class {
    public static void main(String[] args) {
        msg();
        if(isEven()){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
        System.out.println(factorial());
        System.out.println(arraySum());
    }

    public static void msg(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Enter your address: ");
        String address = scanner.nextLine();

        System.out.println("Hello, I am " + name);
        System.out.println("My address is: " + address);
    }

    public static boolean isEven(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number you want to check: ");
        int n = scanner.nextInt();
        return n%2 == 0;
    }

    public static int factorial(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = scanner.nextInt();
        int result = 1;
        for(int i = n; i >= 1; i--){
            result = result * i;
        }
        return result;
    }

    public static int arraySum(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter size of Array: ");
        int n = scanner.nextInt();
        int[] array = new int[n];
        int sum = 0;
        for(int i = 0; i < n; i++){
            System.out.println("Enter " + i + " element: ");
            array[i] = scanner.nextInt();
            sum += array[i];
        }
        return sum;
    }
}
