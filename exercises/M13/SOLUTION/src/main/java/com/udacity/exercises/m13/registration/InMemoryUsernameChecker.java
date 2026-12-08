package com.udacity.exercises.m13.registration;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryUsernameChecker implements UsernameChecker {

    private final Set<String> taken = Set.of("admin", "root", "guest", "support");

    // TODO 2
    @Override
    public boolean usernameExists(String username) {
        if (username == null) {
            return false;
        }
        return taken.contains(username.toLowerCase());
    }

    @Override
    public List<String> takenUsernames() {
        return taken.stream().sorted().toList();
    }
}
