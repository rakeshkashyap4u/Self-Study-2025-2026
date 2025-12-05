package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamIntermediateExample {
	
	  public static void main(String[] args) {
	        List<String> names = Arrays.asList(
	            "rakesh", "kumar", "ravi", "raju", "rakesh", "sunil", "rahul", "rohit"
	        );

	        List<String> result = names.stream()
	            .filter(name -> name.startsWith("r"))             // Keep names starting with 'r'
	            .distinct()                                       // Remove duplicates
	            .map(String::toUpperCase)                         // Convert to uppercase
	            .peek(s -> System.out.println("After map: " + s)) // Debug print
	            .sorted()                                         // Sort alphabetically
	            .skip(1)                                          // Skip the first one
	            .limit(3)                                         // Take only next 3
	            .flatMap(name -> Stream.of(name, name + "_X"))    // Expand each into 2 entries
	            .collect(Collectors.toList());                    // Collect result

	        System.out.println("\nFinal Output List:");
	        result.forEach(System.out::println);
	    }

}
