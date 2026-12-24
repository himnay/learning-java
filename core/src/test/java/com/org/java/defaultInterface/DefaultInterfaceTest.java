package com.org.java.defaultInterface;

import com.org.java.data.Student;
import com.org.java.defaultInterface.diamond.Interface1;
import com.org.java.defaultInterface.diamond.Interface2;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import static com.org.java.data.StudentDataBase.getAllStudents;
import static java.util.Comparator.comparing;
import static org.junit.jupiter.api.Assertions.*;

class DefaultInterfaceTest {

    @Test
    void sortStringsReverseOrder() {
        List<String> names = Arrays.asList("Alpha", "Beta", "Gamma", "Theta");
        names.sort(Comparator.reverseOrder());
        assertEquals("Theta", names.get(0));
        assertEquals("Alpha", names.get(3));
    }

    @Test
    void sortStudentsByName_withNullsLast() {
        List<Student> students = new ArrayList<>(getAllStudents());
        students.addFirst(null);
        students.sort(Comparator.nullsLast(comparing(Student::getName)));
        assertEquals("Adam", students.getFirst().getName()); // first alphabetically
        assertNull(students.getLast()); // without nullsLast the sort throws NullPointerException
    }

    @Test
    void chainedComparators_byGenderThenName() {
        List<Student> students = getAllStudents();
        Comparator<Student> byGender = comparing(Student::getGender);
        students.sort(byGender.thenComparing(Student::getName));
        // females first, and inside each gender by name
        assertEquals(List.of("Emily", "Jenny", "Sophia", "Adam", "Adam", "Dave", "James"),
                students.stream().map(Student::getName).toList());
    }

    @Test
    void diamondProblem_resolvedByOverride() {
        // When a class implements two interfaces with the same default method,
        // it MUST override to resolve ambiguity.
        class Client implements Interface1, Interface2 {
            @Override
            public String methodA() {
                return Interface1.super.methodA() + " chosen by Client"; // picks one side explicitly
            }
        }
        assertEquals("Interface1 chosen by Client", new Client().methodA());
    }

    @Test
    void defaultMethod_canBeCalledViaInterface() {
        Interface1 impl = new Interface1() {}; // anonymous impl using default
        assertEquals("Interface1", impl.methodA());
    }
}
