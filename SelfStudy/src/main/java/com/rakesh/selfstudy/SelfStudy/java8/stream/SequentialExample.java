package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.stream.*;

public class SequentialExample {
    public static void main(String[] args) {

        List<String> names = List.of("A", "B", "C", "D", "E");

        // Step 1: Create a parallel stream
        Stream<String> parallelStream = names.parallelStream();
        System.out.println("Is parallel: " + parallelStream.isParallel()); // true
        
        parallelStream.forEach(name -> {
            System.out.println(Thread.currentThread().getName() + " -> " + name);
        });

        // Step 2: Convert back to sequential
        Stream<String> sequentialStream = names.parallelStream().sequential();
        System.out.println("Is parallel after sequential(): " + sequentialStream.isParallel()); // false

        // Step 3: Process elements
        sequentialStream.forEach(name -> {
            System.out.println(Thread.currentThread().getName() + " -> " + name);
        });
    }
}
