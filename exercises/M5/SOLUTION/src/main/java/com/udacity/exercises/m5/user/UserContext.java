package com.udacity.exercises.m5.user;

import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

// TODO 4
@Component
@Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class UserContext {

    private static final Logger log = LoggerFactory.getLogger(UserContext.class);

    private final String correlationId;

    public UserContext() {
        this.correlationId = UUID.randomUUID().toString().substring(0, 8);
        log.info("UserContext: created for request, correlationId={}", correlationId);
    }

    public String getCorrelationId() {
        return correlationId;
    }
}
