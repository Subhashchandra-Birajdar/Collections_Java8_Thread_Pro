package MapImplementation.Hashmap1;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HashMapExa {
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>(17,0.80f);
        map.put(1,"Akshit");
        map.put(2,"Neha");
        map.put(3,"Subhash");
        map.put(null,"Subhash");
        map.put(null,"Ram");// here duplicate keys mean skip the subhash
        map.put(22,"tishkA"); // provide constant time complexity  O(1)

        System.out.println(map);

        String student = map.get(1); // provide constant time complexity : O(1)
        map.containsKey(22); // provide constant time complexity : O(1)
        System.out.println(student);

        String s = map.get(11);
        System.out.println("Check value present or not :"+s);

        System.out.println(map.containsKey(2));
        System.out.println(map.containsValue("subhash"));
        System.out.println(map.containsValue("Subhash"));

        // loop
//        System.out.println("Loop..................");
//        Set<Integer> keys = map.keySet();
//        for (int i : keys){
//            System.out.println(map.get(i));
//        }

        Set<Map.Entry<Integer, String>> entries = map.entrySet();
        for (Map.Entry<Integer, String> entry : entries){
            System.out.println(entry.getKey()+" : "+entry.getValue().toUpperCase());
        }
    }
}
