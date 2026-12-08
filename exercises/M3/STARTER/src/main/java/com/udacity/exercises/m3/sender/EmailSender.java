package com.udacity.exercises.m3.sender;

// LEARNER_TODO 1: Mark this class so Spring discovers it during component
// scanning and registers it as a managed bean, then finish the send method so
// it prints the message prefixed with "[EMAIL] ".

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

// LEARNER_TODO 3: Designate this sender as the default choice so that an
// unqualified Sender dependency resolves to it when several Sender beans exist.
@Component
@Primary
public class EmailSender implements Sender {

    @Override
    public void send(String message) {
        System.out.println("[EMAIL] " + message);
    }
}
