package Module4.Stacks;

import java.util.Arrays;

public class GenericFixedCapStacks<T> {
    private T[] arr;
    private int N = 0;

    public GenericFixedCapStacks(int capacity) {
        this.arr = (T[]) new Object[capacity];
    }

    public boolean isEmpty(){
        return N == 0;
    }

    public void push(T item){
        arr[N] = item;
        N++;
    }

    public T pop(){
        T item = arr[--N];
        arr[N] = null;
        return item;
    }

    public void display(){
        System.out.println(Arrays.toString(arr));
    }
}
