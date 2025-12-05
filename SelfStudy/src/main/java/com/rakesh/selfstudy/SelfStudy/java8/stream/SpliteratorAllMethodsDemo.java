package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.stream.*;

public class SpliteratorAllMethodsDemo {

    public static void main(String[] args) {

        // Source list
        List<String> names = Arrays.asList("Amit", "Ravi", "Kiran", "Sita", "Raj", "Neha", "Tina");

        // Create a Spliterator from Stream
        Spliterator<String> spliterator1 = names.stream().spliterator();

        // 1️⃣ Estimate total size
        System.out.println("Estimated size: " + spliterator1.estimateSize());

        // 2️⃣ Check characteristics
        int characteristics = spliterator1.characteristics();
        System.out.println("Characteristics value: " + characteristics);

        System.out.println("Has ORDERED? " + spliterator1.hasCharacteristics(Spliterator.ORDERED));
        System.out.println("Has SIZED? " + spliterator1.hasCharacteristics(Spliterator.SIZED));
        System.out.println("Has IMMUTABLE? " + spliterator1.hasCharacteristics(Spliterator.IMMUTABLE));

        System.out.println("\n=== Using tryAdvance() ===");
        Spliterator<String> spliteratorForAdvance = names.stream().spliterator();

        // 3️⃣ Using tryAdvance() to process elements one by one
        while (spliteratorForAdvance.tryAdvance(name -> System.out.println("Name: " + name)));

        System.out.println("\n=== Using trySplit() ===");
        Spliterator<String> split1 = names.stream().spliterator();
        Spliterator<String> split2 = split1.trySplit(); // Split into two halves

        if (split2 != null) {
            System.out.println("Processing Split 1:");
            split1.forEachRemaining(System.out::println);

            System.out.println("Processing Split 2:");
            split2.forEachRemaining(System.out::println);
        } else {
            System.out.println("Spliterator could not be split!");
        }

        System.out.println("\n=== Using forEachRemaining() ===");
        Spliterator<String> spliterator3 = names.stream().spliterator();
        spliterator3.forEachRemaining(name -> System.out.println("Remaining Name: " + name));

        System.out.println("\n=== Creating Parallel Stream using Spliterator ===");
        Spliterator<String> parallelSpliterator = names.spliterator();

        Stream<String> parallelStream = StreamSupport.stream(parallelSpliterator, true); // true → parallel
        parallelStream
                .map(String::toUpperCase)
                .forEach(s -> System.out.println("Parallel processed: " + s));

        System.out.println("\n✅ All Spliterator methods demonstrated successfully!");
    }
}
