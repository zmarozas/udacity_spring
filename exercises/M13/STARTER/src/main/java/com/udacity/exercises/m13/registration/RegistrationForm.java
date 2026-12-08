package com.udacity.exercises.m13.registration;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

// LEARNER_TODO 1: Turn this plain class into a validated registration form.
// The form already carries the five fields the page collects (username, email,
// password, confirmPassword, birthdate) and their getters and setters. Your job
// is to declare the rules each field must satisfy so an invalid submission is
// rejected.
// (a) Require that username, email, password, and confirmPassword each contain
//     actual non-whitespace text, using the built-in "text must be present and
//     not blank" constraint on those four String fields.
// (b) Require that email also has a valid email-address shape, using the
//     built-in email-format constraint, in addition to the not-blank rule.
// (c) Require that birthdate is supplied at all, using the built-in "value must
//     not be null" constraint, so an empty date is reported as a missing field.
// Point each constraint's message at the matching key already defined in
// messages.properties (for example the username-required key) so the wording
// comes from that file. The full list of keys is in the instructions.
// (A class-level annotation will also decorate this class in a later task.)
public class RegistrationForm {

    private String username;

    private String email;

    // LEARNER_TODO 3: Add a password-strength rule to this field.
    // On top of the not-blank rule from LEARNER_TODO 1, require the password to
    // match a strength pattern: at least eight characters, and including at least
    // one lowercase letter, one uppercase letter, and one digit. Use the built-in
    // regular-expression constraint with this pattern (it uses look-aheads to
    // require each character class, then a minimum length of eight):
    //     ^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$
    // Point its message at the weak-password key in messages.properties.
    private String password;

    private String confirmPassword;

    // LEARNER_TODO 5: Require the birthdate to be a date in the past.
    // On top of the "must not be null" rule from LEARNER_TODO 1, add the built-in
    // constraint that rejects today and any future date, and point its message at
    // the past-birthdate key in messages.properties. The @DateTimeFormat below is
    // binding configuration that maps the date input on the form to this
    // LocalDate; leave it in place.
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate birthdate;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }
}
