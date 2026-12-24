package com.org.java.qAnda;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

/** Question: which word occurs most often in a list, and which least often? */
public class StudentsQuestion1 {

    public static void main(String[] args) {

        List<String> words = Arrays.asList("Zohne", "Redy", "Zohne", "Redy", "Stome","Redy");

        // Step 1: count each word
        Map<String, Long> countByWord = words.stream()
                .collect(groupingBy(Function.identity(),counting()));
        System.out.println(countByWord);

        // Step 2: compare the map entries by their count
        String mostFrequent = countByWord.entrySet().stream()
                .max(Map.Entry.comparingByValue()).orElseThrow().getKey();
        System.out.println("most frequent : " + mostFrequent); // Redy

        String leastFrequent = countByWord.entrySet().stream()
                .min(Map.Entry.comparingByValue()).orElseThrow().getKey();
        System.out.println("least frequent : " + leastFrequent); // Stome
    }
}
