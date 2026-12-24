package com.org.java.defaults;

import com.org.java.data.Student;
import com.org.java.data.StudentDataBase;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

public class DefaultMethodExample2 {

    static Comparator<Student> nameComparator = Comparator.comparing(Student::getName);
    static Comparator<Student> gpaComparator = Comparator.comparing(Student::getGpa);
    static Comparator<Student> genderComparator = Comparator.comparing(Student::getGender);
    static Comparator<Student> gradeComparator = Comparator.comparing(Student::getGradeLevel);
    static Consumer<Student> studentConsumer = student -> System.out.println("student : " + student);

    public static void sortByName(List<Student> studentList){

        studentList.sort(nameComparator);
        System.out.println("After Sort BY Name : ");
        studentList.forEach(studentConsumer);
    }

    public static void sortByGPA(List<Student> studentList){

        studentList.sort(gpaComparator);
        System.out.println("After Sort BY GPA : ");
        studentList.forEach(studentConsumer);
    }

    /** nullsFirst puts null students at the front instead of throwing NullPointerException. */
    public static void sortByGenderNullsFirst(){

        List<Student> studentList = new ArrayList<>(StudentDataBase.getAllStudents());
        studentList.add(null);
        studentList.sort(Comparator.nullsFirst(genderComparator));
        System.out.println("After Sort By Gender, nulls first : ");
        studentList.forEach(studentConsumer);

    }


    public static void comparatorChaining(){

        List<Student> studentList = StudentDataBase.getAllStudents();
        studentList.sort(gradeComparator.thenComparing(nameComparator));
        System.out.println("Comparator Chaining List");
        studentList.forEach(studentConsumer);
    }

    public static void main(String[] args) {
        List<Student> studentList = StudentDataBase.getAllStudents();
        System.out.println("Original List");
        studentList.forEach(student -> System.out.println("student : " + student));
        sortByName(studentList);
        sortByGPA(studentList);
        sortByGenderNullsFirst();
        comparatorChaining();
    }
}
