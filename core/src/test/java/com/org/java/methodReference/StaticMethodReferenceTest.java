package com.org.java.methodReference;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.*;

class StaticMethodReferenceTest {

    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i < number; i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    public static List<Integer> findNumbers(List<Integer> list, Predicate<Integer> predicate) {
        return list.stream().filter(predicate).toList();
    }

    @Test
    void isPrime_identifiesPrimes() {
        assertTrue(isPrime(2));
        assertTrue(isPrime(3));
        assertTrue(isPrime(17));
        assertFalse(isPrime(1));
        assertFalse(isPrime(4));
        assertFalse(isPrime(15));
    }

    @Test
    void findNumbers_returnsOnlyPrimes() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 15, 16);
        List<Integer> primes = findNumbers(numbers, StaticMethodReferenceTest::isPrime);
        assertEquals(Arrays.asList(2, 3, 5, 7, 11, 13), primes);
    }

    @Test
    void findNumbers_emptyInputReturnsEmptyList() {
        List<Integer> primes = findNumbers(List.of(), StaticMethodReferenceTest::isPrime);
        assertTrue(primes.isEmpty());
    }
}
