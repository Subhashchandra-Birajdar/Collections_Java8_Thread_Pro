package Sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparatorExa {
    public static void main(String[] args) {
        ArrayList<Object> objects = new ArrayList<>();
        objects.add(10);
        objects.add(100);
        objects.add(91);
        objects.add(78);

        List<Integer> list = Arrays.asList(100, 10, 200, 20);
        list.sort(new IntegerLengthComparator());
        System.out.println(list);

        List<String> list1 = Arrays.asList("banna", "abhijeet", "rajkumar", "mark facebook", "docker");
//        list1.sort(new StringLengthComparator());
//        list1.sort((a,b)-> a.length()-b.length()); // asc with lambda
        list1.sort((a,b)-> b.length()-a.length()); // desc with lambda
        System.out.println(list1);
    }
}

class IntegerLengthComparator implements Comparator<Integer> {

    @Override
    public int compare(Integer o1, Integer o2) {
        return o2 - o1; // desc order
        // return o1-o2 // asc order
    }
}

class StringLengthComparator implements Comparator<String> {

    @Override
    public int compare(String o1, String o2) {
        //return o1.length()-o2.length(); // asc order
        return o2.length() - o1.length();
    }
}
/*
Comparator through custom sorting
 */
