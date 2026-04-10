package collections;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> list2 = new LinkedList<>();
        List<Integer> vector = new Vector<>();

        vector.add(23);
        vector.add(24);
        vector.add(22);
        vector.add(21);

        System.out.println(vector);
    }
}
