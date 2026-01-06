package Java8;

interface MathOperation {
    int operation(int a, int b);
}

public class OverView {
    /*
    Java 8 - Max Code -> minimum code, Object Oriented programming -> functional programming
             Lambda Expression, Streams, Date & Time API,
             Functional Interface, Optional class, Method reference, default & static method in interface

             Lambda expression -> anonymous function (no name, no return type, no access modifier)
             Lambda expression -> use to implement function interface
     */


    public static void main(String[] args) {

        MathOperation add = (a,b)-> a+b;
        MathOperation substract = (a,b)-> a-b;
        System.out.println(add.operation(10,20));
        System.out.println(substract.operation(10,20));


        Thread t1 = new Thread(() -> {
            System.out.println("Hello");
        });
        t1.start();
    }
}