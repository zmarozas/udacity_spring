package com.udacity.exercises.m13.registration.validation;

// LEARNER_TODO 2 (part c of c): Implement the validator behind @UniqueUsername.
// - Implement the validation-framework's single-value validator contract, typed
//   for the @UniqueUsername annotation and a String value (the username):
//   ConstraintValidator<UniqueUsername, String>.
// - Have the validation framework hand this validator the username-lookup
//   component (the one from part a) through the constructor, and keep a reference
//   to it. Spring supplies that bean automatically.
// - In the validation method, treat a null or blank value as valid (the not-blank
//   rule already reports an empty username), and otherwise report the value as
//   valid only when the lookup says the name is not already taken.
public class UniqueUsernameValidator {
}
