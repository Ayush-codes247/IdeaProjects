package Module5.sorting;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer[] array = {12, 15, 91, 82, 31, 5, 10, 28, 39, 41, 46, 78, 27, 43, 59, 65};


//        Selection.sort(array);
//        Insertion.sort(array);
//        Shell.sort(array);
//        Merge.sort(array);
//        System.out.println(Arrays.toString(array));
        BottomUpMerge.sort(array);
        System.out.println(array.length);
        System.out.println(Arrays.toString(array));
    }
}
