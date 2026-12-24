package com.org.java.optional;

import com.org.java.data.Student;
import com.org.java.data.StudentDataBase;

import java.util.Optional;

public class OptionalExample {

    /** Before Optional: the caller cannot see from the signature that null may come back. */
    public static String getStudentName(Student student){

        if(student!=null){
            return  student.getName();
        }else{
            return  null;
        }
    }

    /** With Optional: the return type says that the name may be missing. map does nothing when it is empty. */
    public static Optional<String> getStudentNameOptional(Student student){

        return Optional.ofNullable(student).map(Student::getName);
    }

    public static void main(String[] args) {

        Student student = StudentDataBase.studentSupplier.get();

        System.out.println(getStudentName(student));
        System.out.println(getStudentName(null)); // null: calling a method on it would throw

        System.out.println(getStudentNameOptional(student).orElse("Name is returned as empty."));
        System.out.println(getStudentNameOptional(null).orElse("Name is returned as empty."));
    }
}
