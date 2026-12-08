package com.udacity.exercises.m3.sender;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

// LEARNER_TODO 1: Mark this class so Spring discovers it during component
// scanning and registers it as a managed bean, then finish the send method so
// it prints the message prefixed with "[SMS] ".
@Component
@Qualifier("smsSender")
public class SmsSender implements Sender {

    @Override
    public void send(String message) {
        // Stub: replace with the print described in LEARNER_TODO 1.
        System.out.println("[SMS] " + message);
    }
}
