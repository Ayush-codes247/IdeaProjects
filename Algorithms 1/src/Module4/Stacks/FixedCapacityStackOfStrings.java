package Module4.Stacks;

import java.util.Arrays;

public class FixedCapacityStackOfStrings {
    private String[] arr;
    private int N = 0;

    public FixedCapacityStackOfStrings(int capacity) {
        this.arr = new String[capacity];
    }

    public boolean isEmpty(){
        return N == 0;
    }

    public void push(String item){
        arr[N] = item;
        N++;
    }

    public String pop(){
        String item = arr[--N];
        arr[N] = null;
        return item;
    }

    public void display(){
        System.out.println(Arrays.toString(arr));
    }
}
