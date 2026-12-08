package com.udacity.exercises.m3;

import com.udacity.exercises.m3.sender.Sender;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private Sender primarySender;
    private Sender smsSender;

    // TODO 2 and 4
    public NotificationService(Sender primarySender, @Qualifier("smsSender") Sender smsSender) {
        this.primarySender = primarySender;
        this.smsSender = smsSender;
    }

    public void notifyDefault(String message) {
        primarySender.send(message);
    }

    public void notifyBySms(String message) {
        smsSender.send(message);
    }
}
