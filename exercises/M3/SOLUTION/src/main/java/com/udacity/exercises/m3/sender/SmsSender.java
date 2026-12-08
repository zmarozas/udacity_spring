package com.udacity.exercises.m3.sender;

import org.springframework.stereotype.Component;

// TODO 1
@Component
public class SmsSender implements Sender {

    @Override
    public void send(String message) {
        System.out.println("[SMS] " + message);
    }
}
