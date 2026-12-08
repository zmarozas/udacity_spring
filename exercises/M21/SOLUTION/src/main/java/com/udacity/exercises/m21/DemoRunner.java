package com.udacity.exercises.m21;

import com.udacity.exercises.m21.service.OrderService;
import com.udacity.exercises.m21.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoRunner.class);

    private final ProductService productService;
    private final OrderService orderService;

    public DemoRunner(ProductService productService, OrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
    }

    // TODO 8
    @Override
    public void run(String... args) {
        log.info("--- exercising the service layer ---");

        productService.findBySku("SKU-100");
        productService.listAll();
        orderService.placeOrder("SKU-200", 2);
        orderService.calculateTotal("SKU-200", 2);

        log.info("--- service layer exercise complete ---");
    }
}
