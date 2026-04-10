package Module5.sorting;

import static Module5.sorting.Merge.isSorted;
import static Module5.sorting.Selection.less;

public class BottomUpMerge {
    public static void merge(Comparable[] a, Comparable[] temp, int start, int end, int mid){
        assert isSorted(a, start, mid);
        assert isSorted(a, mid+1, end);

        System.arraycopy(a, 0, temp, 0, a.length);

        int i = start;
        int j = mid + 1;

        for(int k = start; k <= end ; k++){
            if(i>mid){
                a[k] = temp[j++];
            }
            else if(j> end){
                a[k] = temp[i++];
            }
            else if(less(temp[i], temp[j])){
                a[k] = temp[i++];
            }
            else{
                a[k] = temp[j++];
            }
        }

        assert isSorted(a, start, end);

    }

    public static void sort(Comparable[] a){
        int N = a.length;
        Comparable[] aux = new Comparable[N];
        for(int sz = 1; sz < N; sz= sz+sz){
            for(int lo = 0; lo < N - sz; lo+= sz+sz){
                merge(a, aux, lo, lo+sz-1, Math.min(lo+sz+sz-1, N-1));
            }
        }
    }
}
