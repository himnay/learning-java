package com.org.java.lambda;

public class RunnableLambdaExample {

    public static void main(String[] args) {

        /**
         * Prior Java 8
         */

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Inside Runnable 1");
            }
        };

        new Thread(runnable).start();

        //Java 8 - Lambda Syntax

        // ()->{}
        //assigning a lambda to a variable.

        Runnable runnableLambda = () -> {System.out.println("Inside Runnable 2");};

        Runnable runnableLambdaMultiStatements = () -> {
                                        System.out.println("Inside Runnable 3, first statement");
                                        System.out.println("Inside Runnable 3, second statement");
        };

        Runnable runnableLambdaSimple = () -> System.out.println("Inside Runnable 4");

        new Thread(runnableLambda).start();
        new Thread(runnableLambdaMultiStatements).start();
        new Thread(runnableLambdaSimple).start();

        new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("Inside Runnable 5");
            }
        }).start();

        new Thread(() -> System.out.println("Inside Runnable 6")).start();

        // Six threads run at once, so the order of the lines can change from run to run

    }
}
