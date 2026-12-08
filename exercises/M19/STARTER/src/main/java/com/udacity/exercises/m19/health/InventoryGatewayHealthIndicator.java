package com.udacity.exercises.m19.health;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// LEARNER_TODO 3: Build a custom health check that reports on the simulated external
// inventory gateway, so its state shows up as its own component under /actuator/health.
// (a) Make this class implement Actuator's health-contributor contract (the single-method
//     interface whose method returns a health result). Implement that method.
// (b) When the gateway probe succeeds, return a health result whose status is "up"; when
//     it fails, return one whose status is "down". Use the provided probeGateway() helper
//     for the check. Attach a couple of descriptive details to each result (for example the
//     gateway URL below and a short human-readable message) so they appear in the endpoint.
// Because this is a Spring component, Actuator discovers it automatically and folds its
// status into the overall health (one "down" component pulls the whole app's status down).
@Component
public class InventoryGatewayHealthIndicator {

    private static final String GATEWAY_URL = "https://inventory-gateway.internal/api/ping";

    private final boolean gatewayAvailable;

    public InventoryGatewayHealthIndicator(
            @Value("${inventory.gateway.available:true}") boolean gatewayAvailable) {
        this.gatewayAvailable = gatewayAvailable;
    }

    // Simulated probe of the external gateway. Returns true when the gateway is reachable.
    // The inventory.gateway.available property drives this so you can test both states.
    private boolean probeGateway() {
        return gatewayAvailable;
    }
}
