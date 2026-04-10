package Module9;

import java.util.Arrays;
import java.util.Scanner;

public class MaxPQ <Key extends Comparable<Key>>{
    private Key[] pq;
    private int n;

    public MaxPQ(int capacity) {
        pq = (Key[]) new Comparable[capacity + 1];
    }
    public boolean isEmpty(){
        return (n == 0);
    }
    public void insert(Key key){
        pq[++n] = key;
        swim(n);
    }
    public Key delMax(){
        Key max = pq[1];
        exch(1, n--);
        sink(1);
        pq[n + 1] = null;
        return max;
    }

    public void swim(int k){
        while(k > 1 && !less(k, k/2)){
            exch(k, k / 2);
            k /= 2;
        }
    }

    public void sink(int k){
        while(k * 2 <= n){
            int j = 2 * k;
            if(j < n && less(j, j + 1)) j++;
            if(!less(k, j)) break;
            exch(j, k);
            k = j;
        }
    }

    private boolean less(int i, int j) {
        return pq[i].compareTo(pq[j]) < 0;
    }
    private void exch(int i, int j){
        Key t = pq[i];
        pq[i] = pq[j];
        pq[j] = t;
    }

    public void sort(Comparable[] arr){
        int N = arr.length;
        if (N <= 1) return;

        // Build heap (rearrange array) - using 0-based indexing
        for(int k = N/2 - 1; k >= 0; k--){
            sinkArray(arr, k, N);
        }

        // Extract elements from heap one by one
        while(N > 1){
            // Move current root to end
            swap(arr, 0, N - 1);
            N--;
            // Sink down the new root
            sinkArray(arr, 0, N);
        }
    }

    // Helper method for sinking in a 0-indexed array
    private void sinkArray(Comparable[] arr, int k, int n){
        while(2 * k + 1 < n){
            int j = 2 * k + 1; // left child
            if(j + 1 < n && arr[j].compareTo(arr[j + 1]) < 0) j++; // pick larger child
            if(arr[k].compareTo(arr[j]) >= 0) break;
            swap(arr, k, j);
            k = j;
        }
    }
    private void swap(Comparable[] arr, int i, int j){
        Comparable temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        MaxPQ<Integer> maxPQ = new MaxPQ<>(10);
        Comparable[] arr = new Comparable[10];
        Scanner in = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            arr[i] = in.nextInt();
            maxPQ.insert((Integer)arr[i]);
        }
        maxPQ.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
