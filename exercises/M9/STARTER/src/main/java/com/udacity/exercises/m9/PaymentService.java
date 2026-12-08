package com.udacity.exercises.m9;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    // LEARNER_TODO 3: Wire the configuration into this service and report it.
    // (a) Have the container hand this service the configuration-properties bean through
    //     the constructor (constructor injection), and hold onto it in a field.
    // (b) Fill in logActiveConfiguration() so it reads the bound configuration off that
    //     field and logs the resolved values, replacing the placeholder line below. Log
    //     the endpoint, the API key length, the retry max-attempts and backoff, and the
    //     supported-currencies list, so the active profile's values are visible at startup.
    public void logActiveConfiguration() {
        log.info("=== payment-service configuration ===");
        log.info("TODO 3: configuration not wired yet");
        log.info("=====================================");
    }
}
