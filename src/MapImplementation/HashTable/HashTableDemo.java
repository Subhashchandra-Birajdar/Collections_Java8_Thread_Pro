package MapImplementation.HashTable;

import java.util.HashMap;
import java.util.Hashtable;

public class HashTableDemo {
    /*
    Hashtable is synchronized, introduce in jDK 1(Legacy class)
    No null key/value allow
    Slower than hashmap, but perform similar operation
    only linked list in case of collision
     */
    public static void main(String[] args) {
        Hashtable<Integer, String> hashtable = new Hashtable<>();
        hashtable.put(1,"Apple");
        hashtable.put(3,"Bannana");
        hashtable.put(4,"Cherry");
        // get , contains, remove
//        hashtable.put(null,"throw"); // throw exception
//        hashtable.put(11,null); // throw exception
        System.out.println(hashtable);

//        Hashtable<Integer, String> hashtable = new Hashtable<>();
        HashMap<Integer, String> hashMap = new HashMap<>();

        Thread t1 = new Thread(()->{
            for (int i = 0; i < 1000 ; i++) {
                hashMap.put(i,"t1");
            }
        });

        Thread t2 = new Thread(()->{
            for (int i = 1000; i < 2000 ; i++) {
                hashMap.put(i,"t2");
            }
        });
        t1.start();
        t2.start();
        try{
            t1.join();
            t2.join();
        } catch (Exception e){
            e.printStackTrace();
        }
        System.out.println(hashtable.size());

    }
}
