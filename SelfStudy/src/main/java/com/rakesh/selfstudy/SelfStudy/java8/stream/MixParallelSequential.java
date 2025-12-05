package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.stream.IntStream;

public class MixParallelSequential {
    public static void main(String[] args) {
        IntStream.rangeClosed(1, 10)
                 .parallel() // Make it parallel
                 .peek(i -> System.out.println(Thread.currentThread().getName() + " - parallel stage: " + i))
                 .sequential() // Switch back to sequential
                 .forEach(i -> System.out.println(Thread.currentThread().getName() + " - sequential stage: " + i));
    }
}
