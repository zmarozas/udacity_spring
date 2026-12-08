package com.udacity.exercises.m13.registration.validation;

import com.udacity.exercises.m13.registration.UsernameChecker;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

// TODO 2
public class UniqueUsernameValidator implements ConstraintValidator<UniqueUsername, String> {

    private final UsernameChecker usernameChecker;

    public UniqueUsernameValidator(UsernameChecker usernameChecker) {
        this.usernameChecker = usernameChecker;
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }
        return !usernameChecker.usernameExists(value);
    }
}
