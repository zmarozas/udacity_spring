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

        System.out.println("Registered senders: " + registeredSenders.size());
        for (Sender s : registeredSenders) {
            System.out.println(" - " + s.getClass().getSimpleName());
        }
        notificationService.notifyDefault("Your talk has been accepted");
        notificationService.notifyBySms("Reminder: your session starts at 10am");
        // LEARNER_TODO 6: Demonstrate the wired design once the context has
        // loaded.
        // (a) Print how many Sender beans were registered, then print the
        //     simple class name of each one in the injected list.
        // (b) Ask the service to send one default notification and one SMS
        //     notification, passing any message text you like.
        // (c) Run the app and read the console: confirm which concrete sender
        //     handled each call, and watch how the registered count changes
        //     once the environment from LEARNER_TODO 5 is switched on.
    }
}
