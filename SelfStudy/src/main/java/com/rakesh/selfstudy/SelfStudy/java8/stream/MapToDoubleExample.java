package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.stream.*;

public class MapToDoubleExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(4, 16, 25, 36);

        double averageSqrt = numbers.stream()
                                    .mapToDouble(Math::sqrt) // Convert each Integer to double (square root)
                                    .average()
                                    .orElse(0);

        System.out.println("Average square root: " + averageSqrt); // Output: 6.5
    }
}
