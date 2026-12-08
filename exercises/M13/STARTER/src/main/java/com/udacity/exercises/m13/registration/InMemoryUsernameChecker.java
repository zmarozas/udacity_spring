package com.udacity.exercises.m13.registration;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryUsernameChecker implements UsernameChecker {

    private final Set<String> taken = Set.of("admin", "root", "guest", "support");

    // LEARNER_TODO 2 (part a of c): Implement the duplicate-username lookup.
    // This is the repository method your custom username validator (parts b and c)
    // will call. Return whether the given name is already registered by checking it
    // against the taken set above. Match case-insensitively so "Admin" is
    // recognised as a duplicate of "admin", and treat a null name as not taken.
    @Override
    public boolean usernameExists(String username) {
        // Stub: always reports "available", so no name is ever rejected as a
        // duplicate until you implement the lookup.
        return false;
    }

    @Override
    public List<String> takenUsernames() {
        return taken.stream().sorted().toList();
    }
}
