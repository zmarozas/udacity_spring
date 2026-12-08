package com.udacity.exercises.m21.service;

import com.udacity.exercises.m21.observability.Timed;
import org.springframework.stereotype.Service;

// TODO 6
@Service
public class OrderService {

    private final ProductService productService;

    public OrderService(ProductService productService) {
        this.productService = productService;
    }

    public Order placeOrder(String sku, int quantity) {
        Product product = productService.findBySku(sku);
        String orderId = product == null ? "REJECTED" : "ORD-" + sku;
        return new Order(orderId, sku, quantity);
    }

    @Timed(thresholdMillis = 200)
    public double calculateTotal(String sku, int quantity) {
        sleepQuietly(250);
        Product product = productService.findBySku(sku);
        return product == null ? 0.0 : product.price() * quantity;
    }

    private static void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
