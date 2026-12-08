package com.udacity.exercises.m13.registration;

import java.util.List;

public interface UsernameChecker {

    boolean usernameExists(String username);

    List<String> takenUsernames();
}
