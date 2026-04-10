package Module10;


import java.util.LinkedList;
import java.util.Queue;

public class BST<Key extends Comparable<Key>, Value> {
    private class Node{
        private final Key key;
        private Value value;
        private Node left;
        private Node right;
        private int count;
        public Node(Key key, Value value){
            this.key = key;
            this.value = value;
        }

        public Value getValue() {
            return value;
        }

        public void setValue(Value value) {
            this.value = value;
        }
    }
    private Node root;
    public Value get(Key key){
        Node x = root;
        while(x != null){
            int cmp = key.compareTo(x.key);
            if(cmp < 0) x = x.left;
            else if (cmp > 0) x = x.right;
            else return x.value;
        }
        return null;
    }

    public void put(Key key, Value value){
        root = put(root, key, value);
    }
    private Node put(Node x, Key key, Value value){
        if (x == null) return new Node(key, value);
        int cmp = key.compareTo(x.key);
        if(cmp < 0){
            x.left = put(x.left, key, value);
        }else if(cmp > 0){
            x.right = put(x.right, key, value);
        }else{
            x.value = value;
        }
        x.count = size(x.left) + size(x.right) + 1;
        return x;
    }

    public Key floor(Key key){
        Node x = floor(root, key);
        if(x == null) return null;
        return x.key;
    }
    private Node floor(Node x, Key key){
        if(x == null) return null;
        int cmp = key.compareTo(x.key);
        if(cmp < 0) return floor(x.left, key);
        if(cmp == 0) return x;
        Node t =  floor(x.right, key);
        if(t != null) return t;
        else return x;
    }

    public int rank(Key key){
        return rank(key, root);
    }
    private int rank(Key key, Node x){
        if(x == null) return 0;
        int cmp = key.compareTo(x.key);
        if(cmp < 0) return rank(key, x.left);
        else if (cmp > 0) return 1 + size(x.left) + rank(key, x.right);
        else return size(x.left);
    }
    public int size(){
        return size(root);
    }
    private int size(Node x) {
        if(x == null) return 0;
        return x.count;
    }

    public Iterable<Key> keys(){
        Queue<Key> q = new LinkedList<>();
        inorder(root, q);
        return q;
    }

    private void inorder(Node root, Queue<Key> q) {
        if(root == null) return;
        inorder(root.left, q);
        q.add(root.key);
        inorder(root.right, q);
    }

    private void preorder(Node root, Queue<Key> q) {
        if(root == null) return;
        q.add(root.key);
        preorder(root.left, q);
        preorder(root.right, q);
    }

    private void postorder(Node root, Queue<Key> q) {
        if(root == null) return;
        postorder(root.left, q);
        postorder(root.right, q);
        q.add(root.key);
    }

    public Iterable<Key> levelorder() {
        Queue<Key> res = new LinkedList<>();
        if(root == null) return res;

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()){
            Node cur =  q.remove();
            res.add(cur.key);
            if(cur.left != null) q.add(cur.left);
            if(cur.right != null) q.add(cur.right);
        }
        return res;
    }
    public static void main(String[] args) {
        BST<String, Integer> bst = new BST<String, Integer>();
        bst.put("S", 1);
        bst.put("E", 2);
        bst.put("A", 3);
        bst.put("R", 4);
        bst.put("C", 5);
        bst.put("H", 6);
        bst.put("E", 7);
        bst.put("X", 8);
        bst.put("A", 9);
        bst.put("M", 10);
        bst.put("P", 11);
        bst.put("L", 12);
        bst.put("E", 13);
        for(String key : bst.levelorder()) {
            System.out.println(key);
        }
    }
}
