package com.org.java.parallelstreams;

import java.util.function.LongSupplier;
import java.util.stream.LongStream;

public class ParallelStreamExample {

    /** Runs the sum numberOfTimes times and returns the elapsed milliseconds. */
    public static long checkPerformanceResult(LongSupplier sum, int numberOfTimes){

        long start = System.currentTimeMillis();
        for(int i=0;i<numberOfTimes;i++){
            sum.getAsLong();
        }

        long end = System.currentTimeMillis();
        return end-start;
    }

    /** The sum is 500000500000, which does not fit in an int, so this uses LongStream. */
    public static long sum_sequential_stream(){

        return LongStream.rangeClosed(1,1000000)
                .sum();
    }

    public static long sum_parallel_stream(){

        return LongStream.rangeClosed(1,1000000)
                .parallel() // splits the data into multiple parts
                .sum(); // sums each part, then adds the partial sums
    }

    public static void main(String[] args) {

        System.out.println("processors : " + Runtime.getRuntime().availableProcessors());
        System.out.println("sequential sum : " + sum_sequential_stream());
        System.out.println("parallel sum : " + sum_parallel_stream());

        // Rough timing only: no JVM warm-up. On small, cheap work the parallel version can easily be slower.
        long sequentialDuration = checkPerformanceResult(ParallelStreamExample::sum_sequential_stream,20);
        System.out.println("sequentialDuration in milliseconds : " + sequentialDuration);

        long parallelDuration = checkPerformanceResult(ParallelStreamExample::sum_parallel_stream,20);
        System.out.println("parallelDuration in milliseconds : " + parallelDuration);
    }
}
