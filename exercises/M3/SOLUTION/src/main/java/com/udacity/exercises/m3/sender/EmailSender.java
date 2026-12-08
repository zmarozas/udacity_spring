package com.udacity.exercises.m3.sender;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

// TODO 1
@Component
// TODO 3
@Primary
public class EmailSender implements Sender {

    @Override
    public void send(String message) {
        System.out.println("[EMAIL] " + message);
    }
}
