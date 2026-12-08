package com.udacity.exercises.m21.service;

import com.udacity.exercises.m21.observability.Timed;
import org.springframework.stereotype.Service;

import java.util.List;

// TODO 6
@Service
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

    @Timed(thresholdMillis = 50)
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
