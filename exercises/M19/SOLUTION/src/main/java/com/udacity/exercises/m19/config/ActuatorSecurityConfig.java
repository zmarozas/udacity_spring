package com.udacity.exercises.m19.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class ActuatorSecurityConfig {

    // TODO 6
    @Bean
    public SecurityFilterChain actuatorSecurityFilterChain(HttpSecurity http) throws Exception {
        http
                .securityMatcher("/actuator/**")
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().hasRole("ACTUATOR")
                )
                // TODO 5
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    // TODO 7
    @Bean
    public UserDetailsService actuatorUsers() {
        UserDetails operator = User.builder()
                .username("operator")
                .password("{noop}monitor-me")
                .roles("ACTUATOR")
                .build();
        return new InMemoryUserDetailsManager(operator);
    }
}
