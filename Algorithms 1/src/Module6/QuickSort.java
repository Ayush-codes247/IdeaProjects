package Module6;

@SuppressWarnings({"rawtypes", "RedundantExplicitVariableType", "JavaExistingMethodCanBeUsed"})
public class QuickSort {
    public static int partition(Comparable[] a, int lo, int high){
        int i = lo;
        int j = high + 1;
        while(true){
            while(less(a[++i], a[lo])){
                if(i == high) break;
            }
            while(less(a[lo], a[--j])){
                if(j == lo) break;
            }
            if(i >= j) break;
            exch(a, i, j);
        }
        exch(a, j, lo);
        return j;
    }
    public static void quick(Comparable[] a){
        StdRandom.shuffle(a);
        quick(a, 0 , a.length - 1);
    }
    private  static void quick(Comparable[] a, int lo, int hi){
        if(hi <= lo) return;
        int j = partition(a, lo, hi);
        quick(a, lo, j-1);
        quick(a, j+1, hi);
    }
    public static void exch(Comparable[] a, int j, int lo) {
        Comparable temp = a[j];
        a[j] = a[lo];
        a[lo] = temp;
    }

    private static boolean less(Comparable v, Comparable w) {
        return v.compareTo(w) < 0;
    }
}
