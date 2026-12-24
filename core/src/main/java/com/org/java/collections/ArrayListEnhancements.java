package com.org.java.collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Methods Java 8 added to List and Collection. Each replaces a hand-written loop. */
public class ArrayListEnhancements {

    static void listForEach(List<String> names){

        for(String s : names){ // before Java 8
            System.out.println(s);
        }

        names.forEach(s -> System.out.println(s));
    }

    /** Changes every element in place. */
    static void replaceAll(List<String> names){

        names.replaceAll(String::toUpperCase);
        System.out.println("replaceAll : " + names);
    }

    /** Safe removal: removing inside a for-each loop throws ConcurrentModificationException. */
    static void removeIf(List<String> names){

        names.removeIf(name -> name.length()>4);
        System.out.println("removeIf : " + names);
    }

    static void sort(List<String> names){

        names.sort(Comparator.naturalOrder());
        System.out.println("sort : " + names);
    }

    public static void main(String[] args) {

        List<String> names = new ArrayList<>(List.of("Dave", "Jessie", "Alex", "Dan"));

        listForEach(names);
        replaceAll(names);
        removeIf(names);
        sort(names);
    }
}
