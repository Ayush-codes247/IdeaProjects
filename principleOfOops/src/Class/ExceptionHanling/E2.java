package Class.ExceptionHanling;

import java.util.Scanner;

public class E2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        try{
            switch(n){
                case 1:
                    int[] nums = {1, 2, 3};
                    System.out.println(nums[5]);
                    break;
                case 2:
                    int num = n/0;
                    System.out.println(num);
                    break;
                case 3:
                    String s = null;
                    System.out.println(s.length());
                    break;
            }

        }catch (IndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }catch (ArithmeticException e){
            e.printStackTrace();
        }
    }
}
