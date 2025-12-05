package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.stream.*;


//Explanation:
//
//Stream.of("Apple", "Banana", "Cherry", "Mango") → creates a stream of strings.
//
//iterator() → converts the stream into an Iterator.
//
//while (iterator.hasNext()) → iterates through the stream manually.
//
//Once you use iterator(), the stream is consumed — it cannot be reused.

public class StreamIteratorExample {
    public static void main(String[] args) {
        // Create a Stream of Strings
        Stream<String> stream = Stream.of("Apple", "Banana", "Cherry", "Mango");

        // Get the Iterator from the Stream
        Iterator<String> iterator = stream.iterator();

        // Iterate through the stream elements using while loop
        System.out.println("Iterating using Iterator:");
        while (iterator.hasNext()) {
            String fruit = iterator.next();
            System.out.println(fruit);
        }
    }
}
