package com.udacity.exercises.m11.catalog;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    private final List<Product> products = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public ProductRepository() {
        save(new Product(null, "Mechanical Keyboard", "Peripherals", new BigDecimal("89.00")));
        save(new Product(null, "Wireless Mouse", "Peripherals", new BigDecimal("39.50")));
        save(new Product(null, "27-inch Monitor", "Displays", new BigDecimal("249.99")));
        save(new Product(null, "USB-C Hub", "Accessories", new BigDecimal("54.00")));
        save(new Product(null, "Laptop Stand", "Accessories", new BigDecimal("32.25")));
    }

    public List<Product> findAll() {
        return List.copyOf(products);
    }

    public List<Product> findByCategory(String category) {
        return products.stream()
                .filter(product -> product.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst();
    }

    public List<String> findCategories() {
        return products.stream()
                .map(Product::getCategory)
                .distinct()
                .sorted()
                .toList();
    }

    public Product save(Product product) {
        product.setId(sequence.incrementAndGet());
        products.add(product);
        return product;
    }
}
