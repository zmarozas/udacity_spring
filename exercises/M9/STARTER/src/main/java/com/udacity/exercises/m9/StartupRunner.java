package com.udacity.exercises.m9;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(StartupRunner.class);

    private final Environment environment;
    private final PaymentService paymentService;

    public StartupRunner(Environment environment, PaymentService paymentService) {
        this.environment = environment;
        this.paymentService = paymentService;
    }

    @Override
    public void run(String... args) {
        String[] activeProfiles = environment.getActiveProfiles();
        String activeProfile = activeProfiles.length == 0 ? "(default)" : String.join(",", activeProfiles);

        log.info("Active profile      : {}", activeProfile);
        paymentService.logActiveConfiguration();
    }
}
