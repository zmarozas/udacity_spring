package com.udacity.exercises.m13.registration.validation;

import com.udacity.exercises.m13.registration.RegistrationForm;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

// TODO 4
public class PasswordsMatchValidator implements ConstraintValidator<PasswordsMatch, RegistrationForm> {

    @Override
    public boolean isValid(RegistrationForm form, ConstraintValidatorContext context) {
        if (form == null) {
            return true;
        }
        String password = form.getPassword();
        String confirmPassword = form.getConfirmPassword();
        if (password == null || confirmPassword == null) {
            return true;
        }
        if (password.equals(confirmPassword)) {
            return true;
        }
        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate("{user.passwords.mismatch}")
                .addPropertyNode("confirmPassword")
                .addConstraintViolation();
        return false;
    }
}
