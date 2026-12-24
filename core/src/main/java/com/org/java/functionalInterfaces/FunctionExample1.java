package com.org.java.functionalInterfaces;

public class FunctionExample1 {

    /** A function kept in a static field can be reused from any class. */
    public static String appendDefault(String input){

        return FunctionExample.addSomeString.apply(input);
    }

    public static void main(String[] args) {

        System.out.println(appendDefault("hello "));
    }

}
