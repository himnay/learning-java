package com.org.java.streams;

import java.util.ArrayList;
import java.util.stream.Stream;

public class CollectionsvsStreams {

    private CollectionsvsStreams() {
    }

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        names.add("Adam");
        names.add("Jim");
        names.add("Jenny");

        // A collection holds its elements, so it can be read again and again
        names.forEach(System.out::println);
        names.forEach(System.out::println);

        // A stream is a one-time pass over them: a second terminal operation fails
        Stream<String> namesStream = names.stream();
        namesStream.forEach(System.out::println);
        try {
            namesStream.forEach(System.out::println);
        } catch (IllegalStateException e) {
            System.out.println("second use of the stream : " + e.getMessage());
        }
    }
}
