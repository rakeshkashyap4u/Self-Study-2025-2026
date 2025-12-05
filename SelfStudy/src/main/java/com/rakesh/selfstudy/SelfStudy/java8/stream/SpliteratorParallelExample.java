package com.rakesh.selfstudy.SelfStudy.java8.stream;

import java.util.*;
import java.util.concurrent.*;

public class SpliteratorParallelExample {

    public static void main(String[] args) throws InterruptedException, ExecutionException {

        List<String> data = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            data.add("Record-" + i);
        }

        Spliterator<String> spliterator1 = data.spliterator();
        Spliterator<String> spliterator2 = spliterator1.trySplit();  // split once
        Spliterator<String> spliterator3 = (spliterator2 != null) ? spliterator2.trySplit() : null; // split again

        // Executor service with 3 threads
        ExecutorService executor = Executors.newFixedThreadPool(3);

        // Submit each spliterator task to different threads
        Future<?> f1 = executor.submit(() -> {
            System.out.println(Thread.currentThread().getName() + " -> Spliterator 1 processing:");
            spliterator1.forEachRemaining(item -> {
                System.out.println(Thread.currentThread().getName() + " processed " + item);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            });
        });

        Future<?> f2 = executor.submit(() -> {
            if (spliterator2 != null) {
                System.out.println(Thread.currentThread().getName() + " -> Spliterator 2 processing:");
                spliterator2.forEachRemaining(item -> {
                    System.out.println(Thread.currentThread().getName() + " processed " + item);
                    try { Thread.sleep(100); } catch (InterruptedException e) {}
                });
            }
        });

        Future<?> f3 = executor.submit(() -> {
            if (spliterator3 != null) {
                System.out.println(Thread.currentThread().getName() + " -> Spliterator 3 processing:");
                spliterator3.forEachRemaining(item -> {
                    System.out.println(Thread.currentThread().getName() + " processed " + item);
                    try { Thread.sleep(100); } catch (InterruptedException e) {}
                });
            }
        });

        // Wait for all threads to complete
        f1.get();
        f2.get();
        f3.get();
        executor.shutdown();
    }
}
