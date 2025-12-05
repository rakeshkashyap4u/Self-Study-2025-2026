package com.rakesh.selfstudy.SelfStudy.java8.stream;



import java.util.*;
import java.util.stream.*;

public class MapToIntPerson {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
            new Person("Alice", 23),
            new Person("Bob", 30),
            new Person("Charlie", 25)
        );

        // Find the average age
        double avgAge = people.stream()
                              .mapToInt(Person::getAge)
                              .average()
                              .orElse(0);
        double sumAge = people.stream()
                .mapToInt(Person::getAge)
                .sum();

        System.out.println("Average age: " + avgAge); // Output: 26.0
        System.out.println("Sum age: " + sumAge); // Output: 26.0
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
        int sum = numbers.stream()
                .map(n -> n * n) // Stream<Integer>
                .reduce(0, Integer::sum);
        
        int sum2 = numbers.stream()
                .mapToInt(n -> n * n) // Stream<Integer>
                .sum();
    }
}

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}
