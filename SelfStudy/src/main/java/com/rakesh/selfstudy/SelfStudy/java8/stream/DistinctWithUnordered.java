package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.stream.*;


//When to Use .unordered()
//
//✅ Use .unordered() when:
//
//You use parallel streams
//
//You don’t care about element order
//
//You perform aggregate or set-like operations (count(), sum(), min(), max(), distinct())

public class DistinctWithUnordered {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,2,4,5,3,6,7,1,8,9);

        List<Integer> distinctNums = numbers.parallelStream()
                                            .unordered()
                                            .distinct()
                                            .collect(Collectors.toList());

        System.out.println("Distinct (unordered): " + distinctNums);
    }
}

