package Module2;

public class QuickUnionUF {
    private int[] id;

    public QuickUnionUF(int N){
        id = new int[N];
        for(int i = 0 ; i < N ; i++){
            id[i] = i;
        }
    }

    private int root(int i){
        while(i != id[i]){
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
        id[i] = j;
    }

    public void printArray(){
        for(int i = 0 ; i < id.length ; i++){
            System.out.print(id[i] + " ");
        }
    }

    public static void main(String[] args) {

        QuickUnionUF obj = new QuickUnionUF(10);
        obj.union(2,3);
//        obj.union(4,5);
//        obj.union(5,8);
//        obj.union(4,1);
//        obj.union(7,3);
//
//
//        obj.union(2,4);

        obj.printArray();
    }
}
