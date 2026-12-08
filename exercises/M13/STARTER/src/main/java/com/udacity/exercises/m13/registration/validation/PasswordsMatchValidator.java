package com.udacity.exercises.m13.registration.validation;

// LEARNER_TODO 4 (part b of b): Implement the validator behind @PasswordsMatch.
// (a) Implement the validation-framework's validator contract, typed for the
//     @PasswordsMatch annotation and the whole RegistrationForm object (a
//     class-level constraint validates the object, not one field):
//     ConstraintValidator<PasswordsMatch, RegistrationForm>.
// (b) Read the password and confirm-password values off the form. Treat the form
//     as valid when either value is null (the field-level rules already report a
//     missing password) and when the two values are equal.
// (c) When the two values differ, report the form as invalid. So the message
//     appears under the confirm-password field rather than at the top of the
//     form, turn off the default violation, then build a new violation from the
//     passwords-mismatch message key and attach it to the confirmPassword
//     property before adding it. The instructions describe this context API.
public class PasswordsMatchValidator {
}
