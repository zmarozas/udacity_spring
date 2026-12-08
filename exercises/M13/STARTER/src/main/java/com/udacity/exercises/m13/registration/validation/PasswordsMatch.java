package com.udacity.exercises.m13.registration.validation;

// LEARNER_TODO 4 (part a of b): Turn this bare annotation into a class-level
// constraint that checks two fields against each other.
// (a) Declare it as a validation constraint and point it at the validator class
//     PasswordsMatchValidator (which you implement in part b).
// (b) Restrict where it can be placed so it only applies to a whole type (a
//     class), not a single field, because it needs to see more than one field at
//     once.
// (c) Make it available at runtime so the validation framework can read it by
//     reflection.
// (d) Give it the three members every constraint annotation must expose: a
//     message element defaulting to the passwords-mismatch key from
//     messages.properties, a groups element, and a payload element.
// Then place this finished annotation on the RegistrationForm class declaration
// itself, so the whole form is checked for matching passwords.
public @interface PasswordsMatch {
}
