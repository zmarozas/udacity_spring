package com.udacity.exercises.m3.sender;

// LEARNER_TODO 1: Mark this class so Spring discovers it during component
// scanning and registers it as a managed bean, then finish the send method so
// it prints the message prefixed with "[SLACK] ".

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

// LEARNER_TODO 5: Restrict this sender so it is only registered when a named
// environment is active. Use the environment name "slack". Part (b) of this
// step (turning that environment on at run time) and part (c) of this step
// (confirming the sender count) are described in the instructions.
@Component
@Profile("slack")
public class SlackSender implements Sender {

    @Override
    public void send(String message) {
        // Stub: replace with the print described in LEARNER_TODO 1.
        System.out.println("[SLACK] " + message);
    }
}
