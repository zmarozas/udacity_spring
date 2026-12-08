package com.udacity.exercises.m3;

import com.udacity.exercises.m3.sender.Sender;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final Sender primarySender;
    private final Sender smsSender;

    public NotificationService(Sender primarySender, @Qualifier("slack") Sender smsSender) {
        this.primarySender = primarySender;
        this.smsSender = smsSender;
    }

    // LEARNER_TODO 2: Replace any direct creation of senders with constructor
    // injection. Add a constructor that receives two Sender values from Spring
    // and assigns them to the fields above, so this service no longer builds
    // its own dependencies.

    // LEARNER_TODO 4: The second constructor value must be the SMS sender
    // specifically, not the default one. Restrict that one parameter so Spring
    // selects the bean whose name matches the SMS implementation, leaving the
    // first parameter to resolve to the default sender from LEARNER_TODO 3.

    public void notifyDefault(String message) {
        primarySender.send(message);
    }

    public void notifyBySms(String message) {
        smsSender.send(message);
    }
}
