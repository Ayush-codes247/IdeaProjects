import java.util.Scanner;

import static java.lang.Math.pow;

public class ag3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int t = scan.nextInt();
        for(int i = 0; i < t; i++) {
            int n = scan.nextInt();
            int noOfTriangle = (factorial((int) pow(n,2))/(factorial((int)pow(n,2) - 3) * factorial(3)) - (factorial(n)/factorial(n-1) * 4) * 2 - 2 * factorial(n)/factorial(n-1));
            System.out.println(noOfTriangle);
        }
    }

    public static int factorial(int n){
        if(n == 0){
            return 1;
        }
        return n*factorial(n-1);
    }
}
