package com.udacity.exercises.m5.checkout;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private static final Logger log = LoggerFactory.getLogger(CheckoutService.class);

    // LEARNER_TODO 3: A prototype bean injected directly into a singleton service
    // is resolved only once, so the service would keep reusing the very first cart
    // (the bug from the scenario). Instead, give this service a constructor that
    // receives a Spring lookup helper (a factory-like object) that fetches a
    // fresh cart on demand, and store it in a field. Look for Spring's provider
    // or factory helper from the org.springframework.beans.factory package; the
    // container injects one for any bean it manages.

    public void checkout(String customer, String... items) {
        // LEARNER_TODO 3 (continued): Ask the helper for a cart at the start of
        // each call (it returns a fresh instance every time it is asked) so every
        // checkout gets its own cart. Log that the customer is shopping with that
        // cart's instance number, add each of the items to the cart, then log a
        // final line with the cart's instance number and its item count.
        log.info("CheckoutService: '{}' checkout is not wired yet", customer);
    }
}
