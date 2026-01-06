package SetImpl.CopyOnWriteArrayList;

import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArraySet;

public class CopyOnWriteArrayListDemo {
    /*
    Thread Safe, Copy-On-Write- Mechanism
    No duplicate Elements
    Iterators Do not Reflect Modifications
    multiple thread try to read same set then corruption happen we get concurrentModification exception
     */

    // CopyOnWriteArraySet, ConcurrentSkipListSet

    public static void main(String[] args) {
        Set<Integer> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        Set<Integer> concurrentSkipListSet = new ConcurrentSkipListSet<>();

        for (int i = 0; i <= 5; i++) {
            copyOnWriteArraySet.add(i);
            concurrentSkipListSet.add(i);
        }

        System.out.println("Initial CopyOnWriteArraySet : "+copyOnWriteArraySet);
        System.out.println("Initial concurrentSkipListSet : "+concurrentSkipListSet);

//        // Now iterate and modify
//        for (Integer num : copyOnWriteArraySet){
//            System.out.println("Reading from CopyOnWriteArraySet "+num);
//            // Attempting to modify the set during iteration, while giving result this modication not added in set
//            copyOnWriteArraySet.add(6);
//        }
        // System.out.println(copyOnWriteArraySet);

        System.out.println("\nIterating and modifying ConcurrentSkipListSet");
        for (Integer num : concurrentSkipListSet){
            System.out.println("Reading from concurrentSkipListSet "+num);
            // Attempting to modify the set during iteration, while giving result this modication not added in set
            concurrentSkipListSet.add(6);
        }

    }
}
