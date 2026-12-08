package com.udacity.exercises.m9;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

// TODO 1
@ConfigurationProperties(prefix = "payment")
// TODO 2
@Validated
public class PaymentServiceConfig {

    // TODO 2
    @Valid
    private Credentials credentials = new Credentials();

    // TODO 2
    @Valid
    private RetryPolicy retryPolicy = new RetryPolicy();

    // TODO 2
    @NotEmpty
    private List<String> supportedCurrencies;

    public Credentials getCredentials() {
        return credentials;
    }

    public void setCredentials(Credentials credentials) {
        this.credentials = credentials;
    }

    public RetryPolicy getRetryPolicy() {
        return retryPolicy;
    }

    public void setRetryPolicy(RetryPolicy retryPolicy) {
        this.retryPolicy = retryPolicy;
    }

    public List<String> getSupportedCurrencies() {
        return supportedCurrencies;
    }

    public void setSupportedCurrencies(List<String> supportedCurrencies) {
        this.supportedCurrencies = supportedCurrencies;
    }

    public static class Credentials {

        // TODO 2
        @NotBlank
        @Pattern(regexp = "^https?://.+", message = "endpoint must be an http or https URL")
        private String endpoint;

        // TODO 2
        @NotBlank
        @Size(min = 8, message = "apiKey must be at least 8 characters")
        private String apiKey;

        public String getEndpoint() {
            return endpoint;
        }

        public void setEndpoint(String endpoint) {
            this.endpoint = endpoint;
        }

        public String getApiKey() {
            return apiKey;
        }

        public void setApiKey(String apiKey) {
            this.apiKey = apiKey;
        }
    }

    public static class RetryPolicy {

        // TODO 2
        @Min(1)
        @Max(10)
        private int maxAttempts;

        // TODO 2
        @Min(0)
        @Max(60000)
        private long backoffMillis;

        public int getMaxAttempts() {
            return maxAttempts;
        }

        public void setMaxAttempts(int maxAttempts) {
            this.maxAttempts = maxAttempts;
        }

        public long getBackoffMillis() {
            return backoffMillis;
        }

        public void setBackoffMillis(long backoffMillis) {
            this.backoffMillis = backoffMillis;
        }
    }
}
