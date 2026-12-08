package com.udacity.exercises.m15.catalog;

import java.math.BigDecimal;

public record Product(
        long id,
        String name,
        String description,
        BigDecimal price,
        BigDecimal salePrice) {

    public boolean onSale() {
        return salePrice != null;
    }

    public BigDecimal currentPrice() {
        return onSale() ? salePrice : price;
    }
}
