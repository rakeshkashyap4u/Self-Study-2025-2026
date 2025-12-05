package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.stream.*;

public class SpliteratorCharacteristicsDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("A", "D", "C");

        Spliterator<String> spliterator = names.spliterator();

        if (spliterator.hasCharacteristics(Spliterator.ORDERED)) {
            System.out.println("Stream is ordered — safe to use sequentially.");
        }

        
        if (spliterator.hasCharacteristics(Spliterator.SORTED)) {
            System.out.println("✅ List is SORTED");
        } else {
            System.out.println("❌ List is NOT SORTED");
        }
        
        if (spliterator.hasCharacteristics(Spliterator.SIZED)) {
            System.out.println("Size known: " + spliterator.estimateSize());
        }
    }
}
