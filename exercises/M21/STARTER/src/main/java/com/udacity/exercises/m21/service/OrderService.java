package com.udacity.exercises.m21.service;

// LEARNER_TODO 6 (part b of b): Apply the same service-layer markers here.
// (a) Mark the class with the service stereotype so it becomes a managed bean and
//     the logging aspect intercepts its methods (including the call it makes into
//     ProductService).
// (b) The calculateTotal() method below is deliberately slow. Mark it with the
//     timing marker and set a threshold (in milliseconds) low enough that this
//     method trips the warning. Leave placeOrder() unmarked so you can confirm the
//     performance aspect ignores methods without the marker.
// The business logic and constructor injection are already in place; you only add
// the markers.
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
