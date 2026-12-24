package com.org.java.streams;

import com.org.java.data.Student;
import com.org.java.data.StudentDataBase;

import java.util.Optional;

public class StreamsFindAnyFirstExample {

    private StreamsFindAnyFirstExample() {
    }

    private static Optional<Student> findAny(){

        return StudentDataBase.getAllStudents().stream()
                .filter(student -> student.getGpa()>=3.8)
                .findAny();
    }

    private static Optional<Student> findFirst(){

        return StudentDataBase.getAllStudents().stream()
                .filter(student -> student.getGpa()>=3.8)
                .findFirst();
    }

    public static void main(String[] args) {

        Optional<Student> findAnyStudent = findAny();
        if(findAnyStudent.isPresent()){
            System.out.println("findAny :" + findAnyStudent.get());
        }else{
            System.out.println("No Student Found");
        }

        Optional<Student> findFirst = findFirst();
        if(findFirst.isPresent()){
            System.out.println("findFirst :" + findFirst.get());
        }else{
            System.out.println("No Student Found");
        }
        // On a sequential stream both usually return the same student. On a parallel stream findAny may return
        // any match, while findFirst must still return the first one in order.
    }
}
