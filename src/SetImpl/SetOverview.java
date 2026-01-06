package SetImpl;

import java.util.*;

public class SetOverview {
    /*
    Set is a collection that can't contain duplicate element,
    capacity 16, loaf factor 0.75
    preserve insertion order (it does not guarantee that the order will remain constant over time.)
    This class permits the null element.  not synchronized,  it must be synchronized externally.
     class offers constant time performance for the basic operations (add, remove, contains and size
    internal data structure is hashmap
    set --> hashset,LinkedListSet, TreeSet, EnumSet, ConCurrentSkipListSet, CopyOnWriteArraySet

    Hashmap keys are set only that why they are unique
     */
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>(); // fail-fast behavior of an iterator
        //Fail-fast iterators throw ConcurrentModificationExceptio
        set.add(20); // size() isEmpty() contains remove clear
        set.add(5);
        set.add(500);
        set.add(10);
        set.add(220);
//        System.out.println(set);

        Set<Integer> lset = new LinkedHashSet<>();
        //  linked list implementation of the Set
        // maintain insertion order
        // maintains a doubly-linked list running through all of its entries
        // implementation is not synchronized
        // If multiple threads access a linked hash set concurrently, and at least one of the threads modifies the set, it must be synchronized externally.
        // iterator method are fail-fast
        // initial capacity 16, 0.75,
        // more memory consumption
        // methods : addFirst, addLast, getFirst, getLast, removeFirst, removeLast, reversed
        lset.add(5);
        lset.add(500);
        lset.add(10);
        lset.add(220);
        System.out.println(lset.contains(220));
        set.clear();
        System.out.println(lset);

        Set<Integer> integers = Collections.synchronizedSet(lset); // thread safe, instead use ConcurrentSkipListSet
//        integers.add(10);

        // unmodifiable set
        Set<Integer> set1 = Collections.unmodifiableSet(lset);
        set1.add(11); // UnsupportedOperationException

        //TreeSet
        /*
         NavigableSet implementation based on a TreeMap, NavigableSet<E> extends SortedSet<E>
         The elements are ordered using their natural ordering, or by a Comparator
         implementation provides guaranteed log(n)
         TreeSet instance performs all element comparisons using its compareTo (or compare) method
         fail-fast behavior of an iterator, a ConcurrentModificationException
         The addFirst and addLast methods of this class throw UnsupportedOperationException.
         subSet, headSet, tailSet,
         */
        Set<Integer> tset = new TreeSet<>();

    }
}
