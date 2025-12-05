package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.stream.Stream;

public class OnCloseExample {
    public static void main(String[] args) {
        Stream<String> names = Stream.of("A", "B", "C")
            .onClose(() -> System.out.println("✅ Stream Closed!"));

        names.forEach(System.out::println);

        names.close(); // triggers callback
        
        
//        
//        close() closes the stream immediately and triggers cleanup.
//        onClose() adds a cleanup handler that runs when the stream is closed.
    }
}
