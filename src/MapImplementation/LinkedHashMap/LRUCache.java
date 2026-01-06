package MapImplementation.LinkedHashMap;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache<K, V> extends LinkedHashMap<K, V> {
    private int capacity; //ctrl+Al+l = format the code

    public LRUCache(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public static void main(String[] args) {
        LRUCache<String, Integer> studentMap = new LRUCache<>(3);
        studentMap.put("Alice",99);
        studentMap.put("BOB",89);
        studentMap.put("Ram",91);
        studentMap.put("Pavan",99);

        // check how to use putAll() method in map
        System.out.println(studentMap.get("Alice")); // latest use means remove, if put/get
        System.out.println(studentMap);
    }

}
