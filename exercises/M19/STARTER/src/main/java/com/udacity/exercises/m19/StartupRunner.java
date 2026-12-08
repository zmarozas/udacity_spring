package com.udacity.exercises.m19;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {

    private final boolean gatewayAvailable;

    public StartupRunner(@Value("${inventory.gateway.available:true}") boolean gatewayAvailable) {
        this.gatewayAvailable = gatewayAvailable;
    }

    @Override
    public void run(String... args) {
        System.out.println();
        System.out.println("Inventory service is ready. Its monitoring surface is secured with HTTP Basic.");
        System.out.println("Operator credentials: operator / monitor-me  (role ACTUATOR)");
        System.out.println("Simulated inventory gateway available: " + gatewayAvailable);
        System.out.println();
        System.out.println("Try the monitoring endpoints:");
        System.out.println("  Denied (no credentials):");
        System.out.println("    curl -i http://localhost:8080/actuator/health");
        System.out.println("  Allowed (operator credentials):");
        System.out.println("    curl -u operator:monitor-me http://localhost:8080/actuator/health");
        System.out.println("    curl -u operator:monitor-me http://localhost:8080/actuator/info");
        System.out.println("    curl -u operator:monitor-me http://localhost:8080/actuator/metrics");
        System.out.println("    curl -u operator:monitor-me http://localhost:8080/actuator/env");
        System.out.println();
        System.out.println("To watch the health status flip, restart with the gateway turned off:");
        System.out.println("  mvn spring-boot:run -Dspring-boot.run.arguments=--inventory.gateway.available=false");
        System.out.println();
    }
}
