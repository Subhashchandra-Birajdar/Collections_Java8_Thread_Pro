package MapImplementation.ImmutableMap;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ImmutableMapDemo {
    //immutableMap where we can't change the content, means no update/remove/add/delete
    public static void main(String[] args) {
        //hashmap change to unmodifiable list
        HashMap<String, Integer> map = new HashMap<>();
        map.put("A", 67);
        map.put("B", 68);
        map.put("C", 69);
        Map<String, Integer> map2 = Collections.unmodifiableMap(map);
        //map2.put("a",97); // UnsupportedOperationException

        // Java 9,
        Map<String, Integer> map3 = Map.of("S", 9); //limited for 10 entries
//        map3.put("m",3); // UnsupportedOperationException

        Map.ofEntries(Map.entry("AA",11),Map.entry("BB",12));
    }
}
