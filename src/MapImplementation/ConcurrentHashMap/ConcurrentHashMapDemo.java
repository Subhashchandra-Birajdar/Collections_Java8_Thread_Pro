package MapImplementation.ConcurrentHashMap;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

public class ConcurrentHashMapDemo {
    /* .. Achieve Concurrency
    Java 7 : Segment based locking --> 16 segments --> similar hashmap
              Only the segment being written to or read from i locked
              Read : Do not require locking unless there iss a write operation happening on the same segment

    Java 8 : No segmentation
             Compare--And-Swap approach --> no locking except resizing or collision
             Thread A last saw ---> x =42
             Thread A work --> x to 50
             If x is still 45, then change it to 50 else don't change any retry
             Put -- Index
     */

    public static void main(String[] args) {
        //ConcurrentHashMap<String,Integer> cmap = new ConcurrentHashMap<>();
//        ConcurrentSkipListMap<> ccsmap = new ConcurrentSkipListMap<>(); // use this in MultiThreaded environment

        // ConcurrentSkipListMap
    /* Map-->sorted --> Thread safe ----> ConcurrentSkipListMap (Thread Safe TreeMap)
    Probabilistic data structure that allows for efficient search, insert and delete operations
    It is similar to a sorted linkedList but with multiple layers that 'SKIP' over partitions of the list to
    provide faster access to elements.
    [1,2,3,4,5,6,7,8,9] add this number in skip list
    sorted with multiple layer for sorted access
    layer 1 [1,2,3,4,5,6,7,8,9]
    layer 2 [1,3,5,7,9] .. skipped 2,4,5,8
    layer 3 [1,5,9]..similar skip
    * */

    }
}
