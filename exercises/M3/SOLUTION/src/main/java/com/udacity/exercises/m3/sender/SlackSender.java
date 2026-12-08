package com.udacity.exercises.m3.sender;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

// TODO 1
@Component
// TODO 5
@Profile("slack")
public class SlackSender implements Sender {

    @Override
    public void send(String message) {
        System.out.println("[SLACK] " + message);
    }
}
