package ListImplementation.Linkedlist2;

import java.util.LinkedList;

public class LinkedllistExa {
    public static void main(String[] args) {
        // int value, Node next(pointer)
        // node is consider as element in linkedlist = singlyList, double linkedlist, circular linkedlist(head-tail)
        // node = data + ref of next data(node)

        // linkedList behave as arraylist
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1); // not store in continues manner
        list.add(10);
        list.add(20);
        list.get(2); // O(n)
        list.addFirst(12);
        list.addLast(20);
        list.removeFirstOccurrence(10);
        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        System.out.println(list.removeIf(x -> x % 2 == 0));

    }
}
