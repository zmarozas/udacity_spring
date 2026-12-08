package com.udacity.exercises.m5.user;

import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// LEARNER_TODO 4: Right now this bean is shared as a single instance, so the
// same correlation id leaks across every request. Make two changes:
// (a) Mark the bean with the scope that creates one fresh instance per HTTP
//     request (remember the per-request scope from the concepts).
// (b) Because this short-lived bean is injected into a longer-lived singleton
//     controller, also set the proxy mode to the class-based option so the
//     container injects it through a proxy that resolves the real per-request
//     instance on each access.
// The class already generates a short correlation id and logs its own creation,
// so once the scope is right, each request will produce a new id.
@Component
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
