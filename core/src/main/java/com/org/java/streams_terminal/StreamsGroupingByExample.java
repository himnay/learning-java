package com.org.java.streams_terminal;

import com.org.java.data.Student;
import com.org.java.data.StudentDataBase;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static java.util.stream.Collectors.*;

/** groupingBy takes up to three arguments: the key, the kind of map, and what to do with the students of each key. */
public class StreamsGroupingByExample {

    /** One argument: the key. Each group is a List. */
    public static void groupingByGender(){

        Map<String,List<Student>> studentMap =  StudentDataBase.getAllStudents()
                .stream()
                .collect(groupingBy(Student::getGender));

        System.out.println("by gender : " + studentMap);
    }

    /** The key can be computed. */
    public  static void customizedGroupingBy(){

        Map<String,List<Student>> studentMap =  StudentDataBase.getAllStudents()
                .stream()
                .collect(groupingBy(student -> student.getGpa()>= 3.8 ?  "OUTSTANDING" : "AVERAGE"));

        System.out.println("by computed key : " + studentMap);
    }

    /** Two arguments: the second collector works inside each group. Here it groups again. */
    public  static void twoLevelGrouping(){

        Map<Integer,  Map<String,List<Student>>> studentMap =  StudentDataBase.getAllStudents().stream()
                .collect(groupingBy(Student::getGradeLevel,
                        groupingBy(student -> student.getGpa()>= 3.8 ?  "OUTSTANDING" : "AVERAGE")));

        System.out.println("by grade, then by gpa : " + studentMap);
    }

    /** The second collector can be any collector. Here it adds up the notebooks per name. */
    public  static void sumPerGroup(){

        Map<String,Integer> nameNoteBooksMap = StudentDataBase.getAllStudents().stream()
                .collect(groupingBy(Student::getName,
                        summingInt(Student::getNoteBooks)));

        System.out.println("notebooks per name : " + nameNoteBooksMap);
    }

    /** Three arguments: the middle one creates the map. LinkedHashMap keeps the order in which names first appear. */
    public static void threeArgumentGroupingBy(){

        LinkedHashMap<String,Set<Student>> studentMap = StudentDataBase.getAllStudents().stream()
                .collect(groupingBy(Student::getName,LinkedHashMap::new,
                        toSet()));

        System.out.println("in order of appearance : " + studentMap);
    }

    /** maxBy returns an Optional, although a group is never empty. collectingAndThen unwraps it. */
    public  static void topGpaStudentInEachGrade(){

        Map<Integer, Optional<Student>> studentMapOptional =  StudentDataBase.getAllStudents().stream()
                .collect(groupingBy(Student::getGradeLevel,
                        maxBy(Comparator.comparingDouble(Student::getGpa))));

        System.out.println("top gpa, still Optional : " + studentMapOptional);

        Map<Integer, Student> studentMap =  StudentDataBase.getAllStudents().stream()
                .collect(groupingBy(Student::getGradeLevel,
                        collectingAndThen(maxBy(Comparator.comparingDouble(Student::getGpa)),
                                Optional::get)));

        System.out.println("top gpa : " + studentMap);
    }

    public  static void leastGpaStudentInEachGrade(){

        Map<Integer, Student> studentMap =  StudentDataBase.getAllStudents().stream()
                .collect(groupingBy(Student::getGradeLevel,
                        collectingAndThen(minBy(Comparator.comparingDouble(Student::getGpa)),
                                Optional::get)));

        System.out.println("least gpa : " + studentMap);
    }

    public static void main(String[] args) {

        groupingByGender();
        customizedGroupingBy();
        twoLevelGrouping();
        sumPerGroup();
        threeArgumentGroupingBy();
        topGpaStudentInEachGrade();
        leastGpaStudentInEachGrade();
    }
}
