package ListImplementation.CopyOnWriteArrayList;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayListExa {
    /*
    Copy on write means that whenever a write operation
    like adding or removing element
    instead of directly modifying existing list
    a new copy of the list is created, & the modification is applied to that copy
    This ensures that other threads reading the list while it's being modified are unaffected.

    Read Operations : Fast & direct, since they happen on a stable list without interference from modifications.
    write operation : A new Copy of the list is created for every modification.
            The reference to the list is then updated so that subsequent reads ise this new list.

    Use this -- when more read and less write
     */

    /*

     */
    public static void main(String[] args) {
//        List<String> shoppinglist = new ArrayList<>();
        List<String> shoppinglist = new CopyOnWriteArrayList<>();
        shoppinglist.add("Milk");
        shoppinglist.add("Eggs");
        shoppinglist.add("Bread");
        shoppinglist.add("Biscuits");
        System.out.println("Initial shoppinglist List :"+shoppinglist);

        for (String item : shoppinglist){ // perform read and write, first read then write perform
            System.out.println(item);
            if(item.equals("Eggs")){
                shoppinglist.add("Butter"); // with arraylist we get ConcurrentModification Exception, but not with CopyOnWriteArrayList
                System.out.println("Added butter while reading");
            }
        }
        System.out.println("This added after reading that & added ref to new list :"+ shoppinglist);

    }
}
