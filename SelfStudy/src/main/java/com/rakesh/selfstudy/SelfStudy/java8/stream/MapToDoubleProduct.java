package com.rakesh.selfstudy.SelfStudy.java8.stream;



import java.util.*;
import java.util.stream.*;

public class MapToDoubleProduct {
    public static void main(String[] args) {
        List<Products> products = Arrays.asList(
            new Products("Book", 250.50),
            new Products("Laptop", 75000.75),
            new Products("Phone", 30000.25)
        );

        double totalPrice = products.stream()
                                    .mapToDouble(Products::getPrice) // Convert to double stream
                                    .sum();
         DoubleSummaryStatistics doubleSummaryStatistics = products.stream()
                .mapToDouble(Products::getPrice) // Convert to double stream
                .summaryStatistics();

        System.out.println("Total price: " + totalPrice); // Output: 105251.5
        System.out.println(doubleSummaryStatistics); 
    }
}

class Products {
    String name;
    double price;

    Products(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}