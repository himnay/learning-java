package com.org.java.optional;

import com.org.java.data.Bike;
import com.org.java.data.Student;
import com.org.java.data.StudentDataBase;

import java.util.Optional;

public class OptionalMapFlatMapExample {

    /** getName returns a plain String, so map wraps it: Optional of String. */
    public static void optionalMap(){
        Optional<String> nameOptional = StudentDataBase.getOptionalStudent()
                .map(Student::getName);
        System.out.println("nameOptional : " + nameOptional);
    }

    /** getBike already returns an Optional. map would give an Optional of an Optional; flatMap keeps one level. */
    public static void optionalFlatMap(){
        Optional<Bike> bikeOptional = StudentDataBase.getOptionalStudent()
                .flatMap(Student::getBike);
        System.out.println("bikeOptional : " + bikeOptional);
    }

    /** filter keeps the value only if it passes the test, otherwise the result is empty. */
    public static void optionalFilter(){
        Optional<Student> student = StudentDataBase.getOptionalStudent();
        System.out.println("gpa >= 3.5 : " + student.filter(s -> s.getGpa()>=3.5).map(Student::getName));
        System.out.println("gpa >= 4.3 : " + student.filter(s -> s.getGpa()>=4.3).map(Student::getName));
    }

    public static void main(String[] args) {
        optionalMap();
        optionalFlatMap();
        optionalFilter();
    }
}
