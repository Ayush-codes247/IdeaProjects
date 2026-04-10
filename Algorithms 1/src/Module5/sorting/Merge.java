package Module5.sorting;

import static Module5.sorting.Selection.less;



public class Merge {
    public static void merge(Comparable[] a, Comparable[] temp, int start, int mid, int end){
        assert isSorted(a, start, mid);
        assert isSorted(a, mid+1, end);

        for(int i = 0; i < a.length; i++){
            temp[i] = a[i];
        }

        int i = start;
        int j = mid + 1;

        for(int k = start; k <= end ; k++){
            if(i>mid){
                a[k] = temp[j++];
            }
            else if(j > end){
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

    public static void sort(Comparable[] a, Comparable[] temp, int start, int end){
        Integer CUTOFF = 7;
        if(end<=start + CUTOFF - 1) {
            Insertion.sort(a, start, end);
        };
        int mid = start + (end-start)/2;
        sort(a, temp, start, mid);
        sort(a, temp, mid + 1, end);
        if(!less(a[mid+1], a[mid])) return;
        merge(a, temp, start, end, mid);
    }

    public static void sort(Comparable[] a){
        Comparable[] aux = new Comparable[a.length];
        sort(a, aux, 0, a.length-1);
    }

    public static boolean isSorted(Comparable[] a, int start, int end){
        for(int i = start; i < end; i++){
            if(a[i].compareTo(a[i+1])>0){
                return false;
            }
        }
        return true;
    }
}
