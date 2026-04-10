package Module2;


public class Quickfind {
    private int[] id;

    public Quickfind(int[] id) {
        this.id = id;
    }

    public void quickFindUF(int N){
           id = new int[N];
           for(int i = 0; i<N ; i++){
            id[i] = i;
           }
        }

        //If the entries of two indices are equal , then they are said to be connected.
        public boolean connected(int p , int q){
            return id[p] == id[q];
        }


        public void union(int p , int q){
            int pid = id[p];
            int qid = id[q];
            for(int i = 0 ; i<id.length ; i++){
                if(id[i]== pid){
                    id[i]= qid;
                }
            }
        }

    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        Quickfind obj = new Quickfind(arr);
        obj.union(2,3);
        boolean isConnected = obj.connected(2,3);
        System.out.println(isConnected);
    }
}



