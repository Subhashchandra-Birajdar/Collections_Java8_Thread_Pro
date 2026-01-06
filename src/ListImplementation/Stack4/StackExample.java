package ListImplementation.Stack4;

import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(100); // push means add
        stack.push(10);
        System.out.println(stack);
        Integer popped = stack.pop(); // pop means remove from stack
        System.out.println(popped);
        System.out.println(stack);
        stack.push(20);
        stack.push(201);
        Integer peeked = stack.peek(); // peek means display the last element
        System.out.println(peeked);
        System.out.println(stack.isEmpty()); // isEmpty()
        System.out.println(stack.size()); //size

        //vector method access in stack
        stack.add(3);
        System.out.println(stack);

        int search = stack.search(3);
        System.out.println(search);  //search the top object

        // Linkedlist class use as stack like(addLast,addlast,getLast,RemoveLast,size,isEmpty methods)
        // used in single threaded application

    }
}
