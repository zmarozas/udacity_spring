package com.udacity.exercises.m5.pool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnectionPool {

    private static final Logger log = LoggerFactory.getLogger(DatabaseConnectionPool.class);

    private static final int POOL_SIZE = 5;

    // LEARNER_TODO 1: This bean is a singleton, so the container builds exactly
    // one of it. Give it two lifecycle hooks using the standard lifecycle
    // annotations from the jakarta.annotation package (not framework-specific
    // interfaces):
    // (a) A method that runs once, after the bean is fully constructed and its
    //     dependencies are injected. Have it log that the pool is opening, and
    //     include the POOL_SIZE connection count in the message.
    // (b) A method that runs once, just before the bean is destroyed. Have it
    //     log that the pool is closing and releasing its connections.

    public String borrowConnection() {
        return "connection from a pool of " + POOL_SIZE;
    }
}
