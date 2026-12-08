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
        // LEARNER_TODO 6: Drive the demo once the context has loaded, then run
        // the whole app and read the logs to verify all three scopes.
        // (a) Borrow a connection from the injected singleton pool and log it,
        //     then run two checkouts through the service: one customer with two
        //     items and another with one. Use any names and items you like.
        // (b) Start the app and confirm the singleton pool logs its opening line
        //     once, and that the two checkouts report two different cart instance
        //     numbers, each with its own item count (the prototype scope giving
        //     fresh state).
        // (c) With the server still up, send two requests to the /user endpoint
        //     and confirm each response carries a different correlation id, with
        //     a matching creation line in the logs (the request scope).
        // (d) Stop the app and confirm the singleton pool logs its closing line
        //     once (the pre-destroy cleanup running).
    }
}
