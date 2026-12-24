package com.org.java.lambda;

import java.util.Comparator;

public class ComparatorLambda {

    /** A method can take the comparison itself as a parameter. */
    public static int compareTwoIntegers(Comparator<Integer> comparator, int a, int b){

        return comparator.compare(a,b);
    }

    public static void main(String[] args) {

        /**
         * Prior JAVA 8
         */
        Comparator<Integer> comparator  = new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o1.compareTo(o2); // zero if equal, positive if o1 > o2, negative if o1 < o2
            }
        };

        System.out.println("anonymous class, compare(1,2) : " + comparator.compare(1,2));

        /**
         * In JAVA 8: the parameter types can be written or left to the compiler
         */
        Comparator<Integer> withTypes = (Integer  a,Integer b) -> a.compareTo(b);
        Comparator<Integer> withoutTypes = (a,b) -> a.compareTo(b);

        System.out.println("lambda with types, compare(1,2) : " + withTypes.compare(1,2));
        System.out.println("lambda without types, compare(1,2) : " + withoutTypes.compare(1,2));
        System.out.println("passed to a method, compare(3,2) : " + compareTwoIntegers(withoutTypes,3,2));

        /**
         * thenComparing is asked only when the first comparator returns zero.
         */
        Comparator<String> byLength = (a,b) -> Integer.compare(a.length(), b.length());
        Comparator<String> byLengthThenAlphabet = byLength.thenComparing(Comparator.naturalOrder());
        System.out.println("same length, so the alphabet decides : " + byLengthThenAlphabet.compare("bat","ant"));
        System.out.println("different length, so the length decides : " + byLengthThenAlphabet.compare("bat","ants"));
    }
}
