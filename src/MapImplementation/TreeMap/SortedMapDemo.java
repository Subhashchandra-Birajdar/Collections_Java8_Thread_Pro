package MapImplementation.TreeMap;

import java.util.SortedMap;
import java.util.TreeMap;

public class SortedMapDemo {
    public static void main(String[] args) {
//        SortedMap<String,Integer> sortedMap = new TreeMap<>(); // Interface = Class, sort based on the key here
        SortedMap<Integer,String> sortedMap = new TreeMap<>((a,b)-> b-a);
        /*
        public final class String
    implements java.io.Serializable, Comparable<String>, CharSequence,
               Constable, ConstantDesc {
         */
        sortedMap.put(91,"Vivek");
        sortedMap.put(99,"sb");
        sortedMap.put(89,"mohit"); // Time complexity : O(log n)
        sortedMap.put(78,"ram");
//        sortedMap.put("vivek",91);
//        sortedMap.put("sb",99);
//        sortedMap.put("Mohit",89);
//        sortedMap.put("Ram",78);

        System.out.println(sortedMap);

        System.out.println(sortedMap.firstKey());
        System.out.println(sortedMap.lastKey());
//        System.out.println(sortedMap.headMap("sb"));
//        System.out.println(sortedMap.tailMap("Ram"));

    }
}
