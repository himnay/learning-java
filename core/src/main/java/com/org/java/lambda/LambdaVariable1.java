package com.org.java.lambda;

import java.util.function.Consumer;

/** A lambda shares the scope of the method around it, so it cannot declare the same variable name again. */
public class LambdaVariable1 {

    public static void main(String[] args) {

        int i=0;

        //Consumer<Integer> c1 = (i) -> { };      does not compile: i is already defined
        Consumer<Integer> c1 = (a) -> {
            //int i=0;                            does not compile, same reason
            System.out.println("i : " + i + ", a : " + a); // reading i is fine
        };

        c1.accept(5);
    }
}
