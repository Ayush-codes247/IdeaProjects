package Module7;

import java.util.Arrays;

import static Module6.QuickSort.exch;

public class QuickSort3WayPart {
    private static void sort(Comparable[] a, int lo, int hi) {
        if(hi <= lo) return;
        Comparable v = a[lo];
        int lt = lo;
        int gt = hi;
        int i = lo;
        while(i <= gt){
            int cmp = a[i].compareTo(v);
            if(cmp < 0) exch(a, lt++, i++);
            else if(cmp > 0) exch(a, i, gt--);
            else i++;
        }
        sort(a, lo, lt - 1);
        sort(a, gt + 1, hi);
    }

    public static void main(String[] args) {
        Comparable[] arr = {42, -17, 8, 91, 3, -45, 67, 12, -8, 29, 76, 4, -33, 58, 19};
        sort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }
}
