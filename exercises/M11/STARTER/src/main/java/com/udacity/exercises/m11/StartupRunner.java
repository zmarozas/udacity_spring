package com.udacity.exercises.m11;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import com.udacity.exercises.m11.catalog.ProductRepository;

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
        log.info("=== product-catalog started ===");
        log.info("Seeded products : {}", productRepository.findAll().size());
        log.info("Categories      : {}", productRepository.findCategories());
        log.info("Browse the list : http://localhost:{}/products", port);
        log.info("Add a product   : http://localhost:{}/products/new", port);
        log.info("===============================");
    }
}
