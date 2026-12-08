package com.udacity.exercises.m3;

import com.udacity.exercises.m3.sender.Sender;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class NotificationRunner implements CommandLineRunner {

    private final NotificationService notificationService;
    private final List<Sender> registeredSenders;

    public NotificationRunner(NotificationService notificationService, List<Sender> registeredSenders) {
        this.notificationService = notificationService;
        this.registeredSenders = registeredSenders;
    }

    @Override
    public void run(String... args) {
        // TODO 6
        System.out.println("Registered senders: " + registeredSenders.size());
        for (Sender sender : registeredSenders) {
            System.out.println(" - " + sender.getClass().getSimpleName());
        }

        notificationService.notifyDefault("Your talk has been accepted");
        notificationService.notifyBySms("Reminder: your session starts at 10am");
    }
}
