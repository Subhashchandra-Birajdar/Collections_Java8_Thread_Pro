package Java8.FunctionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        /*
        Functional interface -> contain only one abstract method, best practice is provide annotation
    1. Predicate : -> Functional Interface (@FunctionalInterface)
                       contain abstract test() method,
                       Boolean value function
                       predicate is hold the condition return the boolean result

         */

        Predicate<Integer> isEven = x -> x > 2;
        System.out.println(isEven.test(12));
        //isEven.and(anotherPredicate);
    /*
    2. Function --> Functional interface
                    Take input and return result , perform some operation
                    contains abstract apply() method
     */

        // Function<Integer,Integer> mean Function<Input is Integer,Output is Integer>
        // same as function UnaryOperator<T>
        Function<Integer, Integer> doubleIt = x -> x * x;
        Function<Integer, Integer> tripIt = x -> 3 * x;
        // apply, compose, andThen
        System.out.println("Function : " + doubleIt.apply(12));
        System.out.println("Function : " + doubleIt.compose(tripIt).apply(12));

        Function<Object, Object> identity = Function.identity();
        Object apply = identity.apply(5);
        System.out.println(apply);

        //Consumer -- accept()
        Consumer<Integer> consumer = System.out::println;
        // only take the input, not return result
        System.out.println("Consumer with method reference");
        consumer.accept(10);

        System.out.println("\n");
        List<Integer> list = Arrays.asList(1, 2, 3, 4);
        Consumer<List<Integer>> consumer1 = x -> {
            for (int i : x) {
                System.out.println(i);
            }
        };
        consumer1.accept(list);


        // Supplier -- get(), not take input but return result like db connection return, operation return
        System.out.println("\nSupplier test"); //
        Supplier<String> supplier = () -> "Hello SB";
        System.out.println(supplier.get());

        // take two input instead of one
        // biPredicate, BiConsumer, BiFunction, no BiSupplier
//        BiFunction<T,T,R> same as BinaryOperator<T>
//        BiConsumer
//        BiPredicate

        // inside ForEach(consumer) use
        // inside filter(Predicate) use
        // inside map(function) use

        // method reference --> use method without invoking  & on place of lambda expression
        List<Integer> list1 = Arrays.asList(11, 12, 13);
        list1.forEach(System.out::println); // more concise way instead of lambda expression

        List<String> names = Arrays.asList("a","aa","aaa");
//        List<Phones> list2 = names.stream().map(x -> new Phones(x)).toList(); // labmda expression
        List<Phones> listOfPhones = names.stream().map(Phones::new).toList(); // method reference
    }
}
class Phones{
    String name;

    public Phones(String name) {
        this.name = name;
    }
}
