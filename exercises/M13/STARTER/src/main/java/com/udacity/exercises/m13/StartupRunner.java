package com.udacity.exercises.m13;

import com.udacity.exercises.m13.registration.UsernameChecker;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

    private final UsernameChecker usernameChecker;
    private final Environment environment;

    public StartupRunner(UsernameChecker usernameChecker, Environment environment) {
        this.usernameChecker = usernameChecker;
        this.environment = environment;
    }

    @Override
    public void run(String... args) {
        String port = environment.getProperty("server.port", "8080");
        log.info("=== signup-service started ===");
        log.info("Taken usernames : {}", usernameChecker.takenUsernames());
        log.info("Register here   : http://localhost:{}/register", port);
        log.info("Try the taken name 'admin' to see the unique-username error.");
        log.info("==============================");
    }
}
