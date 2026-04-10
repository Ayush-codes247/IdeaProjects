package Module2;

public class WeightedQuickUnionUF {
    private final int[] id;
    private final int[] size;
    private int count;

    public WeightedQuickUnionUF(int N){
        count = N;
        id = new int[N];
        size = new int[N];
        for(int i = 0 ; i < N ; i++){
            id[i] = i;
            size[i] = 1;
        }
    }

    private int root(int i){
        while(i != id[i]){
            id[i] = id[id[i]];
            i = id[i];
        }
        return i;
    }

    public boolean connected(int p , int q){
        return root(p) == root(q);
    }

    public void union(int p ,int q){

        int i = root(p);
        int j = root(q);
        if(i == j){
            return;
        }
        if(size[i] < size[j]){
            id[i] = j;
            size[j] += size[i];
        }
        else{
            id[j] = i;
            size[i] +=size[j];
        }

        count-- ;
    }

    public void printArray() {
        for (int i = 0; i < id.length; i++) {
            System.out.print(id[i] + " ");
        }

        System.out.println();

        System.out.println("Size array: ");
        for (int i = 0; i < size.length; i++) {
            System.out.print(size[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        WeightedQuickUnionUF obj = new WeightedQuickUnionUF(10);
        obj.union(2,3);
        obj.printArray();

    }
}
