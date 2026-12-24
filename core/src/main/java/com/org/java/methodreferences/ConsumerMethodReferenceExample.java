package com.org.java.methodreferences;

import com.org.java.data.Student;
import com.org.java.data.StudentDataBase;

import java.util.function.Consumer;

public class ConsumerMethodReferenceExample {

    /**
     * instance::instancemethod - the instance is System.out, the student is the argument
     */
    static Consumer<Student>  c1= System.out::println;


    /**
     * Class::instancemethod - the student itself is the instance. c2 and c3 do the same.
     */
    static Consumer<Student> c2 = (student -> student.printListOfActivities());
    static Consumer<Student> c3 = (Student::printListOfActivities);

    public static void main(String[] args) {

        StudentDataBase.getAllStudents().forEach(c1);
        StudentDataBase.getAllStudents().forEach(c2);
        StudentDataBase.getAllStudents().forEach(c3);
    }

}
