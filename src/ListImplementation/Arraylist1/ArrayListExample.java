package ListImplementation.Arraylist1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayListExample {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(1000);
        list.add(1);
        list.add(2);
        list.add(200);
        list.add(100);
        list.add(20);

        System.out.println(list.get(2));
        System.out.println(list.size());

        // for loop
        for (int i =0; i<list.size();i++){
            System.out.println(list.get(i));
        }

        System.out.println(list.contains(50));
        System.out.println(list.remove(2));

        list.add(0,100);
        list.trimToSize();

        // for each
        System.out.println("For Each");
        for (int value : list){
            System.out.println(value);
        }

        List<String> list1 = Arrays.asList("Monday", "Tuesday");
        System.out.println(list.getClass().getName());
        System.out.println(list1.getClass().getName());

        // new version of java, it return unmodifiable list
//        List<Integer> integers = List.of(10, 20, 30);
//        integers.set(1,20);

        list.remove(Integer.valueOf(100));
        System.out.println(list);

        Object[] array = list.toArray();
        Integer[] array1 = list.toArray(new Integer[0]);

        Collections.sort(list);
        System.out.println(list);
    }
}
