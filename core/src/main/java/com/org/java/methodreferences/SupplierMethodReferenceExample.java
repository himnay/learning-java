package com.org.java.methodreferences;

import com.org.java.data.Student;

import java.util.function.Supplier;

/** Class::new is a constructor reference. The Supplier takes no argument, so it picks the no-argument constructor. */
public class SupplierMethodReferenceExample {

    static Supplier<Student> studentSupplier = Student::new;

    public static void main(String[] args) {

        System.out.println(studentSupplier.get());
    }
}
