package com.udacity.exercises.m15.catalog;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {

    private final List<Product> products = List.of(
            new Product(1, "Trail Runner Backpack",
                    "A 28-litre pack built for long days on the trail.",
                    new BigDecimal("119.00"), new BigDecimal("89.00")),
            new Product(2, "Insulated Water Bottle",
                    "Keeps drinks cold for 24 hours and hot for 12.",
                    new BigDecimal("34.00"), null),
            new Product(3, "Merino Hiking Socks",
                    "Soft, breathable merino wool in a three-pack.",
                    new BigDecimal("24.00"), new BigDecimal("18.00")),
            new Product(4, "Folding Camp Stove",
                    "A compact stove that packs down to the size of a phone.",
                    new BigDecimal("59.00"), null));

    public List<Product> findAll() {
        return products;
    }

    public Optional<Product> findById(long id) {
        return products.stream()
                .filter(product -> product.id() == id)
                .findFirst();
    }
}
