package com.udacity.exercises.m5.pool;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConnectionPool {

    private static final Logger log = LoggerFactory.getLogger(DatabaseConnectionPool.class);

    private static final int POOL_SIZE = 5;

    // TODO 1
    @PostConstruct
    public void openPool() {
        log.info("DatabaseConnectionPool: opening pool with {} connections", POOL_SIZE);
    }

    // TODO 1
    @PreDestroy
    public void closePool() {
        log.info("DatabaseConnectionPool: closing pool and releasing {} connections", POOL_SIZE);
    }

    public String borrowConnection() {
        return "connection from a pool of " + POOL_SIZE;
    }
}
