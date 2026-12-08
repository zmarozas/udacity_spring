package com.udacity.exercises.m13.registration.validation;

// LEARNER_TODO 2 (part b of c): Turn this bare annotation into a custom
// single-field constraint that rejects an already-taken username.
// - Declare it as a validation constraint and point it at the validator class
//   UniqueUsernameValidator (which you implement in part c).
// - Restrict where it can be placed so it only applies to a single field.
// - Make it available at runtime so the validation framework can read it by
//   reflection.
// - Give it the three members every constraint annotation must expose: a
//   message element defaulting to the duplicate-username key from
//   messages.properties, a groups element, and a payload element. The
//   instructions name the standard signatures.
// Once finished, place this annotation on the username field in RegistrationForm.
public @interface UniqueUsername {
}
