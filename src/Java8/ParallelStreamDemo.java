package Java8;

import java.util.List;
import java.util.stream.Stream;

public class ParallelStreamDemo {
    public static void main(String[] args) {
        /*
        A type of stream that enables parallel processing of elements
        allowing multiple threads to process parts of the stream simultaneously
        This can significantly improve the performance for large data sets
        workload is distributed across multiple threads
         */

        // without parallel stream
        long startTime = System.currentTimeMillis();
        List<Integer> list = Stream.iterate(1, x -> x + 1).limit(20000).toList();
        List<Long> factorialist = list.stream().map(ParallelStreamDemo::factorial).toList();
        long endTimes = System.currentTimeMillis();
        System.out.println("TIME taken with sequential stream :"+(endTimes-startTime)+" ms");


        // Parallel stream are most effective for CPU-intensive or large datasets where tasks are independent
        // They may add overhead for simple tasks or small datasets
        startTime = System.currentTimeMillis();
        factorialist = list.parallelStream().map(ParallelStreamDemo::factorial).toList();
        endTimes = System.currentTimeMillis();
        System.out.println("TIME taken with parallel stream :"+(endTimes-startTime)+" ms");

        //
    }

    private static long factorial(int n){
        long result =1;
        for (int i = 2; i <= n; i++) {
            result*=i;
        }
        return result;
    }
}
