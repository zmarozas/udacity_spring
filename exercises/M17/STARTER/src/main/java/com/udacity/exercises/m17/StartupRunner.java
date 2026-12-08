package com.udacity.exercises.m17;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

    @Override
    public void run(String... args) {
        log.info("Order store is ready. Try these to exercise the global exception handler:");
        log.info("  Home page:              http://localhost:8080/");
        log.info("  Successful purchase:    http://localhost:8080/products/1/buy?quantity=2");
        log.info("  Product not found:      http://localhost:8080/products/99/buy");
        log.info("  Insufficient stock:     http://localhost:8080/products/2/buy?quantity=3");
        log.info("  Unexpected server error: http://localhost:8080/boom");
    }
}
