package com.udacity.exercises.m7;

import org.springframework.boot.SpringApplication;

// LEARNER_TODO 2: Turn this plain class into the application's entry point.
// Mark it with the single composed Spring Boot annotation that bundles
// configuration, component scanning, and auto-configuration together, so the
// container bootstraps from this class. The main method below already hands the
// class to the Boot launcher; it just needs that annotation to take effect.
public class BookmarksApp {

    public static void main(String[] args) {
        SpringApplication.run(BookmarksApp.class, args);
    }
}
