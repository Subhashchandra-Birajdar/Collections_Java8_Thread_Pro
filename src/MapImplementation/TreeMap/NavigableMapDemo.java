package MapImplementation.TreeMap;

import java.util.NavigableMap;
import java.util.TreeMap;

public class NavigableMapDemo {
    // TreeMap implement NavigableMap(I)
    // NavigableMap(I) extends SortedMap(I), providing more powerful navigation options such as
    // finding the closest matching key or retrievinf the map in reverse order

    public static void main(String[] args) {
       //ctrl + shit + ^ or down to move the lines in intellij
       NavigableMap<Integer,String> navigableMap = new TreeMap<>();
        navigableMap.put(5,"five");
        navigableMap.put(1,"one");
        navigableMap.put(3,"three");
        System.out.println(navigableMap);
        System.out.println(navigableMap.lowerEntry(1111));
        System.out.println(navigableMap.ceilingKey(3));
        System.out.println(navigableMap.higherKey(3));
        System.out.println(navigableMap.higherKey(3));
        System.out.println(navigableMap.descendingMap());


    }
}
