package com.udacity.exercises.m5;

import com.udacity.exercises.m5.checkout.CheckoutService;
import com.udacity.exercises.m5.pool.DatabaseConnectionPool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CheckoutRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(CheckoutRunner.class);

    private final CheckoutService checkoutService;
    private final DatabaseConnectionPool connectionPool;

    public CheckoutRunner(CheckoutService checkoutService, DatabaseConnectionPool connectionPool) {
        this.checkoutService = checkoutService;
        this.connectionPool = connectionPool;
    }

    @Override
    public void run(String... args) {
        // TODO 6
        log.info("CheckoutRunner: borrowed a {}", connectionPool.borrowConnection());

        checkoutService.checkout("Ada", "Keyboard", "Mouse");
        checkoutService.checkout("Grace", "Monitor");

        log.info("CheckoutRunner: startup demo done; server is up, try GET http://localhost:8080/user");
    }
}
