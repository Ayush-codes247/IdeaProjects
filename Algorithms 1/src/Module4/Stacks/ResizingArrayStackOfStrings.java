package Module4.Stacks;

public class ResizingArrayStackOfStrings {
    private String[] s;
    private int N;

    public ResizingArrayStackOfStrings(String[] s) {
        this.s = s;
    }

    public void push(String item){
        if(N == s.length){
            resize(2*s.length);
        }
        s[N++] = item;
    }

    private void resize(int capacity){
        String[] copy = new String[capacity];
        for(int i = 0; i < N ; i++){
            copy[i] = s[i];
        }
        s = copy;
    }

    private String pop(){
        String item = s[--N];
        if(N > 0 && N == s.length/4){
            resize(s.length/2);
        }
        return item;
    }
}
