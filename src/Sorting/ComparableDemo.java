package Sorting;

import java.util.ArrayList;
import java.util.List;

public class ComparableDemo {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();
        list.add(new Student("Charlie",3.5));
        list.add(new Student("Alice",3.5));
        list.add(new Student("Bob",3.7));
        list.add(new Student("Mark",4.5));
        list.sort(null); // natural ordering
        System.out.println(list);


//        List<Integer> list1 = new ArrayList<>();
//        list1.add(2);
//        list1.add(11);
//        list1.add(1);
//        list1.add(4);
//        list1.add(9);
//        list1.sort(null); // natural ordering
//        System.out.println(list1);
    }
}
