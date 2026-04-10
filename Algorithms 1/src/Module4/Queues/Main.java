package Module4.Queues;

public class Main {
    public static void main(String[] args) {
        LinkedListQueueOfStrings stack = new LinkedListQueueOfStrings();
        stack.enqueue("to");
        stack.enqueue("be");
        stack.enqueue("or");
        stack.enqueue("not");
        stack.enqueue("to");
        stack.enqueue("be");

        stack.display();
        System.out.println(stack.dequeue());
        stack.display();
    }
}
