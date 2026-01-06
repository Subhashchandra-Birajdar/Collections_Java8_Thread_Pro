package MapImplementation.LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map;
/*
linkedhashmap is subclass of hashmap
use double linked list, store insertion order, memory overhead than hashmap
 */
public class LinkedHashMapDemo {
    public static void main(String[] args) {
//        LinkedHashMap<String,Integer> linkedHashMap = new LinkedHashMap<>(10,0.5f,false);
        LinkedHashMap<String,Integer> linkedHashMap = new LinkedHashMap<>(10,0.5f,true);
        linkedHashMap.put("guava",13);
        linkedHashMap.put("orange",10);
        linkedHashMap.put("apple",20);

        linkedHashMap.get("guava"); //LRU : least recently use, like cache, if true

        for (Map.Entry<String, Integer> entries : linkedHashMap.entrySet()){
            System.out.println(entries.getKey()+" ; "+entries.getValue());
        }
    }
}
