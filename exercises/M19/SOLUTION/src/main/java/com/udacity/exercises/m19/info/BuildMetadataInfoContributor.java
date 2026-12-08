package com.udacity.exercises.m19.info;

import java.util.Map;

import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;

// TODO 4
@Component
public class BuildMetadataInfoContributor implements InfoContributor {

    @Override
    public void contribute(Info.Builder builder) {
        builder.withDetail("build", Map.of(
                "application", "inventory-service",
                "version", "1.0.0",
                "buildTimestamp", "2026-06-02T09:00:00Z",
                "team", "fulfillment-platform"
        ));
    }
}
