package Module4.Stacks;

public class LinkedStackOfStrings {
    private Node head;
    private Node tail;

    public boolean isEmpty(){
        return head == null;
    }

    public void push(String item){
        Node node = new Node(item);
        node.next = head;
        head = node;
        if(tail == null){
            tail = head;
        }
    }

    public String pop(){
        String item = head.item;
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

    private class Node{
        String item;
        Node next;

        public Node(String item) {
            this.item = item;
        }

        public Node(String item, Node next) {
            this.item = item;
            this.next = next;
        }
    }


}
