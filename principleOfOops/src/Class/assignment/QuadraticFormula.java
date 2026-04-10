package Class.assignment;

import java.util.Scanner;

public class QuadraticFormula {
    public static void quadratic(int a, int b, int c){
        int D = b*b - 4 * a * c;
        if(D < 0){
            System.out.println("No real solutions!");
        }else{
            double ans1 = (-b + Math.sqrt(D)) / (2 * a);
            double ans2 = (-b - Math.sqrt(D)) / (2 * a);
            if(ans1 == ans2){
                System.out.println("One real solution : " + ans1);
            }else{
                System.out.println("Two real solution : " + ans1 + " "+ ans2);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        quadratic(a, b, c);
    }
}
