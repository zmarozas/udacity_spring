package com.udacity.exercises.m9;

import java.util.List;

import org.springframework.stereotype.Component;

// LEARNER_TODO 1: Turn this plain class into a type-safe configuration holder so
// Spring Boot binds the external "payment" settings onto its fields at startup.
// (a) Replace the placeholder @Component below with the annotation that maps a group
//     of external properties onto this class, and give it the prefix that matches the
//     "payment" branch of the YAML files (so payment.* keys land on these fields).
// (b) Keep the two nested static classes (Credentials and RetryPolicy) as the homes
//     for the grouped sub-settings; the binder fills a nested object whenever a
//     property key descends into it (for example payment.credentials.endpoint).
// The application class already turns on configuration-property scanning, so once this
// is a configuration-properties class it is picked up automatically.
//
// LEARNER_TODO 2: Make the binding validate, and fail fast, when the configuration is
// invalid, then add the per-field rules. First add the class-level annotation that
// switches on validation for a configuration-properties class (without it, broken
// values bind silently and the app starts anyway). Then add the constraints below, and
// remove the stub default values so the real bound values are validated.
//   (a) On the nested Credentials: endpoint must not be blank and must look like an
//       http or https URL; apiKey must not be blank and must be at least 8 characters.
//       Also mark the credentials field below so validation cascades into the nested
//       object.
//   (b) On the nested RetryPolicy: maxAttempts must be between 1 and 10, and
//       backoffMillis must be between 0 and 60000. Also mark the retryPolicy field
//       below so validation cascades into that nested object.
//   (c) supportedCurrencies must not be empty (at least one currency configured).
@Component
public class PaymentServiceConfig {

    private Credentials credentials = new Credentials();

    private RetryPolicy retryPolicy = new RetryPolicy();

    private List<String> supportedCurrencies = List.of();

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

        // Stub default; replace with a real bound value (TODO 2 adds the validation).
        private String endpoint = "(endpoint not configured yet)";

        // Stub default; replace with a real bound value (TODO 2 adds the validation).
        private String apiKey = "(stub-key)";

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

        private int maxAttempts;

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
