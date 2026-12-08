package com.udacity.exercises.m19.health;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.stereotype.Component;

// TODO 3
@Component
public class InventoryGatewayHealthIndicator implements HealthIndicator {

    private static final String GATEWAY_URL = "https://inventory-gateway.internal/api/ping";

    private final boolean gatewayAvailable;

    public InventoryGatewayHealthIndicator(
            @Value("${inventory.gateway.available:true}") boolean gatewayAvailable) {
        this.gatewayAvailable = gatewayAvailable;
    }

    @Override
    public Health health() {
        if (probeGateway()) {
            return Health.up()
                    .withDetail("gateway", GATEWAY_URL)
                    .withDetail("message", "Inventory gateway responded to the ping check")
                    .build();
        }
        return Health.down()
                .withDetail("gateway", GATEWAY_URL)
                .withDetail("message", "Inventory gateway did not respond to the ping check")
                .build();
    }

    private boolean probeGateway() {
        return gatewayAvailable;
    }
}
