package MapImplementation.WeakHashMap;

import java.lang.ref.WeakReference;

public class Gc {
    public static void main(String[] args) {
        // Strong Reference example
        Phone phone = new Phone("Apple", "17 pro max"); // object created in heap
//        System.out.println(phone);
        phone = null; //
//        System.gc();
//        System.out.println(phone);

        // // WeakReference  example
        WeakReference<Phone> phoneWeakReference = new WeakReference<>(new Phone("Apple", "17 pro max")); // object created in heap
        System.out.println(phoneWeakReference.get());
        System.gc();
        try {
            Thread.sleep(10000);
        } catch (Exception e) {

        }
        System.out.println(phoneWeakReference.get());
    }


}

class Phone {
    String brand;
    String model;

    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}
