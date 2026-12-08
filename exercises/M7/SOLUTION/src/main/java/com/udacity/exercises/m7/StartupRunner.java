package com.udacity.exercises.m7;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

    private final Environment environment;

    public StartupRunner(Environment environment) {
        this.environment = environment;
    }

    @Override
    public void run(String... args) {
        String[] activeProfiles = environment.getActiveProfiles();
        String activeProfile = activeProfiles.length == 0 ? "(default)" : String.join(",", activeProfiles);

        log.info("=== bookmark-service started ===");
        log.info("Active profile : {}", activeProfile);
        log.info("Server port    : {}", environment.getProperty("server.port", "8080"));
        log.info("Datasource URL : {}", environment.getProperty("spring.datasource.url", "(none configured)"));
        log.info("Try the endpoint: GET http://localhost:{}/hello", environment.getProperty("server.port", "8080"));
        log.info("================================");
    }
}
