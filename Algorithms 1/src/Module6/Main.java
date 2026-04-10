package Module6;

import java.util.Arrays;

import static Module6.KthLargest.select;
import static Module6.QuickSort.quick;

public class Main {
    public static void main(String[] args) {
        Comparable[] arr = {42, -17, 8, 91, 3, -45, 67, 12, -8, 29, 76, 4, -33, 58, 19};

        int k = 10 ;
        Comparable ans = select(arr, k);
        System.out.println(ans);
        quick(arr);
        System.out.println(Arrays.toString(arr));
    }
}
