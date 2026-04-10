package Module4.Stacks;

public class Main {
    public static void main(String[] args) {
        LinkedStackOfStrings stack = new LinkedStackOfStrings();
        
        stack.push("to");
        stack.push("be");
        stack.push("or");
        stack.push("not");
        stack.push("to");
        stack.push("be");

        FixedCapacityStackOfStrings stack2 = new FixedCapacityStackOfStrings(10);

        stack2.push("to");
        stack2.push("be");
        stack2.push("or");
        stack2.push("not");
        stack2.push("to");
        stack2.push("be");

        stack2.display();

        System.out.println(stack2.pop());

        stack2.display();




//        stack.display();
//        System.out.println(stack.pop());
//        stack.display();
    }
}
