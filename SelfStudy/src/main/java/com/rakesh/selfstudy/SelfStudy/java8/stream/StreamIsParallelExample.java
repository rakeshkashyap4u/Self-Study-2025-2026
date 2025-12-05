package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.stream.*;

public class StreamIsParallelExample {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Amit", "Ravi", "Kiran", "Sita", "Raj");

        // Sequential Stream (default)
        Stream<String> sequentialStream = names.stream();
        System.out.println("Sequential Stream isParallel(): " + sequentialStream.isParallel());

        // Convert to Parallel Stream
        Stream<String> parallelStream = names.parallelStream();
        System.out.println("Parallel Stream isParallel(): " + parallelStream.isParallel());

        // Convert Sequential Stream → Parallel
        Stream<String> convertedToParallel = names.stream().parallel();
        System.out.println("Converted Stream isParallel(): " + convertedToParallel.isParallel());

        // Convert Parallel Stream → Sequential
        Stream<String> backToSequential = names.parallelStream().sequential();
        System.out.println("Back to Sequential isParallel(): " + backToSequential.isParallel());
    }
}
