package Module4.Stacks;

import java.util.Iterator;

public class GenericLLStacks<T> implements Iterable<T> {
    private Node head;
    private Node tail;

    public boolean isEmpty(){
        return head == null;
    }

    public void push(T item){
        Node node = new Node(item);
        node.next = head;
        head = node;
        if(tail == null){
            tail = head;
        }
    }

    public T pop(){
        T item = head.item;
        head = head.next;
        return item;
    }

    public void display(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.item + "->");
            temp = temp.next;
        }
        System.out.println("END!");
    }

    public Iterator<T> iterator() {
        return new ListIterable();
    }

    private class ListIterable implements Iterator<T>{
        private Node temp = head;
        public boolean hasNext() {
            return temp != null;
        }

        public T next() {
            T item = head.item;
            temp = temp.next;
            return item;
        }
    }

    private class Node{
        T item;
        Node next;

        public Node(T item) {
            this.item = item;
        }

        public Node(T item, Node next) {
            this.item = item;
            this.next = next;
        }
    }

}
