package Module6;

import static Module6.QuickSort.partition;

public class KthLargest {
    public static Comparable select(Comparable[] a, int k) {
        int lo = 0;
        int hi = a.length - 1;
        while(lo <= hi){
            int j = partition(a, lo, hi);
            if(j < k)  lo = j + 1;
            else if(j > k) hi = j - 1;
            else return a[j];
        }
        return a[k];
    }
}
