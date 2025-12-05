package com.rakesh.selfstudy.SelfStudy.java8.stream;



import java.util.*;
import java.util.stream.*;

public class MapToLongProduct {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Book", 500),
            new Product("Laptop", 75000),
            new Product("Phone", 30000)
        );

        long totalPrice = products.stream()
                                  .mapToLong(Product::getPrice)
                                  .sum();

        System.out.println("Total price: " + totalPrice); // Output: 105500
    }
}


class Product {
    String name;
    long price;

    Product(String name, long price) {
        this.name = name;
        this.price = price;
    }

    public long getPrice() {
        return price;
    }
}