package com.org.java.optional;

import com.org.java.data.Student;

import java.util.Optional;

/** Three ways to say what happens when an Optional is empty. */
public class OptionalOrElseExample {

    /** The default is a ready value. */
    public static String optionalOrElse(Optional<Student> student){
        return student.map(Student::getName).orElse("Default");
    }

    /** The default comes from a Supplier that runs only when the Optional is empty: use it when the default is costly. */
    public static String optionalOrElseGet(Optional<Student> student){
        return student.map(Student::getName).orElseGet(()->"Default");
    }

    /** No default makes sense, so fail with an exception of your choice. */
    public static String optionalOrElseThrow(Optional<Student> student){
        return student.map(Student::getName).orElseThrow(()->new IllegalStateException("No Data available"));
    }

    public static void main(String[] args) {

        Optional<Student> noStudent = Optional.empty();

        System.out.println(optionalOrElse(noStudent));
        System.out.println(optionalOrElseGet(noStudent));
        try {
            optionalOrElseThrow(noStudent);
        } catch (IllegalStateException e) {
            System.out.println("orElseThrow threw : " + e.getMessage());
        }
    }
}
