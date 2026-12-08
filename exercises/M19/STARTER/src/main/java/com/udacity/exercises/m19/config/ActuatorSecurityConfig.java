package com.udacity.exercises.m19.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;

// LEARNER_TODO 5: Inside the filter-chain bean below, switch on HTTP Basic authentication
// so a client can present a username and password on each request (use the framework
// default Basic setup). Without this, there is no way for the operator to supply credentials.
//
// LEARNER_TODO 6: Lock the monitoring surface down so the configuration takes effect and
// protects only the Actuator endpoints:
// (a) Add an annotation alongside the @Configuration already on this class that switches on
//     Spring Security's web filter chain.
// (b) In the filter-chain bean below, scope this chain to the Actuator URL space (the
//     "/actuator/**" path) so it governs the monitoring endpoints and leaves anything else
//     alone.
// (c) Require that every request into that space is performed by a user holding the
//     ACTUATOR role (authorize requests by role rather than permitting them all).
@Configuration
public class ActuatorSecurityConfig {

    @Bean
    public SecurityFilterChain actuatorSecurityFilterChain(HttpSecurity http) throws Exception {
        // Stub: builds an unconfigured chain, so nothing is protected yet. Scope this chain to
        // /actuator/**, authorize by role, and add HTTP Basic authentication before returning.
        return http.build();
    }

    // LEARNER_TODO 7: Provide a single in-memory test user for HTTP Basic to authenticate
    // against. Build a user with a username and password who is granted the ACTUATOR role,
    // and return a user-details service backed by that one in-memory user. The exact username
    // and password to use are in instructions.md. (For a teaching exercise you can store the
    // password with the {noop} prefix so no password encoder is required.)
    @Bean
    public UserDetailsService actuatorUsers() {
        // Stub: no users, so every login fails. Replace with an in-memory user holding the
        // ACTUATOR role (TODO 7).
        return username -> null;
    }
}
