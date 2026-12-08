package com.udacity.exercises.m9;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    // TODO 3
    private final PaymentServiceConfig config;

    public PaymentService(PaymentServiceConfig config) {
        this.config = config;
    }

    // TODO 3
    public void logActiveConfiguration() {
        PaymentServiceConfig.Credentials credentials = config.getCredentials();
        PaymentServiceConfig.RetryPolicy retryPolicy = config.getRetryPolicy();

        log.info("=== payment-service configuration ===");
        log.info("Endpoint            : {}", credentials.getEndpoint());
        log.info("API key length      : {}", credentials.getApiKey().length());
        log.info("Retry max attempts  : {}", retryPolicy.getMaxAttempts());
        log.info("Retry backoff (ms)  : {}", retryPolicy.getBackoffMillis());
        log.info("Supported currencies: {}", config.getSupportedCurrencies());
        log.info("=====================================");
    }
}
