package ListImplementation.Vector3;

import java.util.LinkedList;
import java.util.Vector;

public class VectorExa {
    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>(5,3);
        vector.add(10);
        vector.add(10);
        vector.add(10);
        vector.add(10);
        vector.add(10);
        vector.add(10);
        vector.add(10);
        vector.add(10);
        vector.add(10);
        System.out.println(vector.capacity());

        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(1);
        linkedList.add(1);
        linkedList.add(1);
        linkedList.add(1);
        linkedList.add(1);
        Vector<Object> obj = new Vector<>(linkedList);
        System.out.println(obj);
        obj.add(1000);
        obj.add(1,20);
        System.out.println(obj.get(0));
        obj.set(0,200);
        //obj.remove(20);// out of range
        System.out.println(obj.size());
        // contains, isempty,
        linkedList.clear();
        System.out.println(linkedList);
    }
}
