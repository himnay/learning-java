package com.org.java.lambda;

import java.util.function.Consumer;

/** A lambda may change a field, but a local variable it uses must be effectively final. */
public class LambdaVariable2 {

    static int value =4;

    public static void main(String[] args) {

        int local=10; // effectively final: assigned once

        Consumer<Integer> c1 = (a) -> {
            value=6;     // allowed: a field
            //local=20;  does not compile: a local variable used in a lambda must stay unchanged
            System.out.println("a + local : " + (a+local));
        };
        //local=30;      does not compile either: local would no longer be effectively final

        System.out.println("value before : " + value);
        c1.accept(2);
        System.out.println("value after : " + value);
    }
}
