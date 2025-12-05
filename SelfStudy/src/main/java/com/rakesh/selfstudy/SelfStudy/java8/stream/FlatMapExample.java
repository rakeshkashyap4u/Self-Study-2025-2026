package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.stream.*;

public class FlatMapExample {
    public static void main(String[] args) {
        List<List<String>> listOfLists = Arrays.asList(
            Arrays.asList("A", "B"),
            Arrays.asList("C", "D"),
            Arrays.asList("E", "F")
        );

        // Using flatMap to flatten nested lists
        List<String> flatList = listOfLists.stream()
                                           .flatMap(List::stream)
                                           .collect(Collectors.toList());

        System.out.println(flatList); // Output: [A, B, C, D, E, F]
        
        List<String> words = Arrays.asList("Java", "Stream");

        List<Character> chars = words.stream()
                                     .flatMap(word -> word.chars().mapToObj(c -> (char)c))
                                     .collect(Collectors.toList());

        System.out.println(chars); // Output: [J, a, v, a, S, t, r, e, a, m]
    }
}
