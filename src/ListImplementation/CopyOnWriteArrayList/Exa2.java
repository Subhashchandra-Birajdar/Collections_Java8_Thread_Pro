package ListImplementation.CopyOnWriteArrayList;


import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Exa2 {
    public static void main(String[] args) {
//        List<String> shoppinglist = new ArrayList<>(); // exception in read thread :java.util.ConcurrentModificationException
        List<String> shoppinglist = new CopyOnWriteArrayList<>();
        shoppinglist.add("Milk");
        shoppinglist.add("Eggs");
        shoppinglist.add("Bread");
        Thread readerThread = new Thread(()-> {
            try{
                while (true){
                    for(String items : shoppinglist){
                        System.out.println("Reading items :"+ items);
                        Thread.sleep(100); // small delay to simulate work
                    }
                }
            } catch (Exception e){
                System.out.println("exception in read thread :"+e);
            }
        });

        Thread writerThread = new Thread(()-> {
            try {
                Thread.sleep(500); // Delay to allow rading to start first
                shoppinglist.add("New Item");
                System.out.println("Removed New Item from the list ");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        readerThread.start();
        writerThread.start();
    }
}
