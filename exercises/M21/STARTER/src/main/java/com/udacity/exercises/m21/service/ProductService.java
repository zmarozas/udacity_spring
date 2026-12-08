package com.udacity.exercises.m21.service;

import java.util.List;

// LEARNER_TODO 6 (part a of b): Make this class part of the service layer the
// aspects observe.
// (a) Mark the class with the service stereotype so Spring manages it as a bean
//     and the logging aspect's "service bean" pointcut matches its methods.
// (b) The listAll() method below is deliberately slow. Mark it with the timing
//     marker so the performance aspect watches it, and set a threshold (in
//     milliseconds) low enough that this method trips the warning.
// (Apply the same two ideas to OrderService in part b. The business logic here is
// already written; you only add the markers.)
public class ProductService {

    private static final List<Product> CATALOG = List.of(
            new Product("SKU-100", "Mechanical Keyboard", 89.99),
            new Product("SKU-200", "USB-C Hub", 39.50),
            new Product("SKU-300", "Laptop Stand", 24.00)
    );

    public Product findBySku(String sku) {
        return CATALOG.stream()
                .filter(product -> product.sku().equals(sku))
                .findFirst()
                .orElse(null);
    }

    public List<Product> listAll() {
        sleepQuietly(120);
        return CATALOG;
    }

    private static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
