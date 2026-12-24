package com.org.java.parallelstreams;

import java.util.stream.IntStream;

public class SumClient {

    public static void main(String[] args) {

        // Wrong way: many threads update one shared field. total += input is read, add, write,
        // so two threads can read the same total and one update is lost.
        Sum sum=new Sum();
        IntStream.rangeClosed(1,1000)
                .parallel()
                .forEach(sum::performSum);
        System.out.println("shared mutable field : " + sum.getTotal() + " (often less than 500500, varies per run)");

        // Right way: no shared state. Each thread sums its own part and the stream combines the parts.
        int total = IntStream.rangeClosed(1,1000)
                .parallel()
                .sum();
        System.out.println("sum() : " + total); // always 500500
    }
}
