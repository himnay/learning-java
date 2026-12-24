package com.org.java.imperativevsdeclarative;

import java.util.stream.IntStream;

public class ImperativeVsDeclarativeExample1 {

    public static void main(String[] args) {

        // sum of integers for the range from 0 to 100
        /**
         * Imperative style: you say how to do it, step by step.
         */
        int sum=0;
        for(int i=0;i<=100;i++){
                sum+=i; // changes a variable on every step, so it cannot simply be split across threads
        }
        System.out.println("Sum is : "+sum);


        /**
         * Declarative style: you say what you want and the library decides how.
         * No variable changes, so adding .parallel() would still give the right result.
         */
        int sum1= IntStream.rangeClosed(0,100)
                .sum();

        System.out.println("sum1 : " + sum1);

    }

}
