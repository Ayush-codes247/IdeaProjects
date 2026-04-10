package Module4.Queues;

public class LinkedListQueueOfStrings {
    private Node head;
    private Node tail;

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

    public boolean isEmpty(){
        return head == null;
    }

    public String dequeue(){
        String item = head.item;
            head = head.next;
        if(isEmpty()){
            head = tail;
        }
        return item;
    }

    public void enqueue(String item){
        Node node = new Node(item);
        if(tail == null){
            node.next = head;
            head = node;
            tail = head;
        }
        else {
            tail.next = node;
            tail = node;
        }
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.item + "->");
            temp = temp.next;
        }
        System.out.println("END!");
    }
}
