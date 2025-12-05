package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.stream.*;

public class StreamTerminalExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3, 7, 2, 8, 4, 6, 1, 5, 2, 7);

        System.out.println("Original Numbers: " + numbers);

        // --- forEach & forEachOrdered ---
        System.out.println("\nforEach (may be unordered in parallel):");
        numbers.parallelStream().forEach(n -> System.out.print(n + " "));

        System.out.println("\nforEachOrdered (maintains order even in parallel):");
        numbers.parallelStream().forEachOrdered(n -> System.out.print(n + " "));

        // --- count ---
        long count = numbers.stream().count();
        System.out.println("\n\nCount: " + count);

        // --- anyMatch, allMatch, noneMatch ---
        boolean anyEven = numbers.stream().anyMatch(n -> n % 2 == 0);
        boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);
        boolean noneNegative = numbers.stream().noneMatch(n -> n < 0);

        System.out.println("\nanyMatch(even?): " + anyEven);
        System.out.println("allMatch(even?): " + allEven);
        System.out.println("noneMatch(negative?): " + noneNegative);

        // --- findFirst, findAny ---
        Optional<Integer> first = numbers.stream().findFirst();
        Optional<Integer> any = numbers.parallelStream().findAny();

        System.out.println("\nfindFirst(): " + first.orElse(-1));
        System.out.println("findAny(): " + any.orElse(-1));

        // --- min and max ---
        Optional<Integer> min = numbers.stream().min(Integer::compareTo);
        Optional<Integer> max = numbers.stream().max(Integer::compareTo);

        System.out.println("\nMin: " + min.orElse(-1));
        System.out.println("Max: " + max.orElse(-1));

        // --- reduce (3 variants) ---
        Optional<Integer> sum1 = numbers.stream().reduce((a, b) -> a + b);
        int sum2 = numbers.stream().reduce(0, (a, b) -> a + b);
        int sum3 = numbers.stream().reduce(0, Integer::sum);

        System.out.println("\nreduce(BinaryOperator): " + sum1.orElse(0));
        System.out.println("reduce(identity, accumulator): " + sum2);
        System.out.println("reduce(identity, accumulator as method reference): " + sum3);

        // --- collect ---
        List<Integer> evenList = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("\ncollect(toList): " + evenList);

        Set<Integer> uniqueSet = numbers.stream()
            .collect(Collectors.toSet());
        System.out.println("collect(toSet): " + uniqueSet);

        String joined = numbers.stream()
            .map(String::valueOf)
            .collect(Collectors.joining(", "));
        System.out.println("collect(joining): " + joined);

        // --- summary statistics ---
        IntSummaryStatistics stats = numbers.stream()
            .mapToInt(Integer::intValue)
            .summaryStatistics();
        System.out.println("\nSummary Statistics: " + stats);
    }
}
