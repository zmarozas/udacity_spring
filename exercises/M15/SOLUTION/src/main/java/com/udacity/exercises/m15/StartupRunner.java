package com.udacity.exercises.m15;

import com.udacity.exercises.m15.catalog.ProductRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

    private final ProductRepository productRepository;
    private final Environment environment;

    public StartupRunner(ProductRepository productRepository, Environment environment) {
        this.productRepository = productRepository;
        this.environment = environment;
    }

    @Override
    public void run(String... args) {
        String port = environment.getProperty("server.port", "8080");
        long saleCount = productRepository.findAll().stream()
                .filter(product -> product.onSale())
                .count();
        log.info("=== product-catalog started ===");
        log.info("Products loaded : {}", productRepository.findAll().size());
        log.info("On sale         : {}", saleCount);
        log.info("Browse catalog  : http://localhost:{}/products", port);
        log.info("About page      : http://localhost:{}/about", port);
        log.info("===============================");
    }
}
