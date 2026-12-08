package com.udacity.exercises.m23.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

// LEARNER_TODO 5 (part b of b): Turn on the machinery that lets a method-level
// authorization rule actually run. Add the class-level annotation (on this @Configuration
// class) that enables method-level security checks across the application, so that the
// pre-invocation authorization rule you add in DocumentService.deleteDocument is honored.
// The three users below (a plain user, an admin, and a non-owner) are already provided
// for you to test the rule against; you only add this one annotation.
@Configuration
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails alice = User.builder()
                .username("alice")
                .password("{noop}password")
                .roles("USER")
                .build();
        UserDetails admin = User.builder()
                .username("admin")
                .password("{noop}password")
                .roles("USER", "ADMIN")
                .build();
        UserDetails mallory = User.builder()
                .username("mallory")
                .password("{noop}password")
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(alice, admin, mallory);
    }
}
