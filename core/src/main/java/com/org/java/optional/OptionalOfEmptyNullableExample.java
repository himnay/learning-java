package com.org.java.optional;

import java.util.NoSuchElementException;
import java.util.Optional;

public class OptionalOfEmptyNullableExample {

    /** Use when the value may be null: null becomes an empty Optional. */
    public static Optional<String> ofNullable(String value){
        return Optional.ofNullable(value);
    }

    /** Use when the value must not be null: null throws NullPointerException. */
    public static Optional<String> of(String value){
        return Optional.of(value);
    }

    public static Optional<String> empty(){
        return Optional.empty();
    }

    public static void main(String[] args) {

        System.out.println(ofNullable("Hello")); // Optional[Hello]
        System.out.println(ofNullable(null));    // Optional.empty
        System.out.println(of("Hello"));         // Optional[Hello]

        try {
            of(null);
        } catch (NullPointerException e) {
            System.out.println("Optional.of(null) throws " + e.getClass().getSimpleName());
        }

        // Wrong way: get() on an empty Optional. Prefer orElse, orElseGet or ifPresent.
        try {
            empty().get();
        } catch (NoSuchElementException e) {
            System.out.println("empty().get() throws " + e);
        }
    }
}
