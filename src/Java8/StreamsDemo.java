package Java8;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamsDemo {
    public static void main(String[] args) {
        // Process collections of data in a functional and declarative manner
        // without streams apply loops,if else,increase code level
        // improve readability & maintainability, simplify , less error
        // Enable parallelism

        // what is stream ?
        // a sequence of elements supporting functional and declarative programming

        // how to use streams
        // Source, Intermediate,  Terminal operation

        // infinite stream create using stream.generate/stream.iterate

        List<Integer> list = Arrays.asList(1, 2, 4, 5, 6);
        List<Integer> res = list.stream()
                .filter(x -> x % 2 == 0)
                .map(x -> x * x)
                .sorted((a, b) -> b - a) // reverse order
                .limit(2)
                .skip(1)
                .toList();
        System.out.println(res);



        // Intermediate Operations transform a stream into another stream
        // They are lazy, meaning they dont execute until a terminal operation in involved.
        // filter, map, distinct,sorted,chars


        // terminal operator
        // count,collect, reduce, anymatch,allmatch,nonematch,findFirst, findAny

        // recude : Combines element to produce a single result
//        Optional<Integer> reduce = list.stream().reduce((x, y) -> x + y);
//        Optional<Integer> reduce = list.stream().reduce(Integer::sum);
        Integer i = list.stream().reduce(Integer::sum).get();

        // stateful(like distinct) and stateless element(like map)
    }
}
