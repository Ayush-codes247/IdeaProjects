package Class.ExceptionHanling;

import java.util.Arrays;

public class E3 {
    public static void main(String[] args) {
        int[] arr = new int[10];
        try{
            for(int i = 0; i <= 10; i++) {
                arr[i] = i;
            }
            System.out.println(Arrays.toString(arr));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        finally {
            int l = arr.length;
            for (int i = 0; i < l; i++) {
                arr[i] = i;
            }
            System.out.println(Arrays.toString(arr));
        }
    }


}
