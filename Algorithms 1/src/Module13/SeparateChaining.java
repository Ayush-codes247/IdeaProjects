package Module13;

import java.util.Objects;

public class SeparateChaining<Key, Value> {
    private int M = 97;
    private Node[] st = new Node[M];

    private static class Node {
        private Object key;
        private Object value;
        private Node next;

        public Node(Object key, Object value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SeparateChaining<?, ?> that = (SeparateChaining<?, ?>) o;
        return M == that.M && Objects.deepEquals(st, that.st);
    }

    public int hashCode(Key key) {
        return (key.hashCode() & 0x7fffffff) % M;
    }

    public void put(Key key, Value value) {
        int i = hashCode(key);
        for(Node x = st[i]; x != null; x = x.next){
            if(key.equals(x.key)) {x.value = value;}
        }
        st[i] = new Node(key, value, st[i]);
    }

    public Value get(Key key) {
        int i = hashCode(key);
        for(Node x = st[i]; x != null; x = x.next){
            if(key.equals(x.key)) return (Value)x.value;
        }
        return null;
    }

}
