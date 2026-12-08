# Module 13 Exercise: A Registration Form with Validation

## Scenario

You are building the sign-up screen for a small web app. Anyone can type a username, an email, a password, a password confirmation, and a date of birth, then press Register. Right now nothing stops a visitor from claiming a name that is already in use, entering "not-an-email" as their address, choosing the password "1", mistyping the confirmation, or setting a birthday in the year 2099. A real registration form has to catch all of that and tell the visitor, field by field, exactly what to fix.

In this exercise you turn a blank, unguarded form into a fully validated one. Some of the rules are built into Bean Validation and you simply declare them. Two of the rules are specific to this form, so you write them yourself: one that rejects a username already taken, and one that checks the two password boxes match each other.

## What you will build

A working `signup-service` web app. When the exercise is done, opening `http://localhost:8080/register` shows a registration form. Submitting it runs every validation rule: blank fields, a malformed email, a weak password, a taken username, mismatched passwords, and a non-past birthdate are each rejected, and the matching message appears directly under the field at fault. A submission that satisfies every rule redirects to a success page that greets the new user by name. All of the wording comes from a `messages.properties` file, so the messages are ready to be translated.

## Before you start

- Run the app to see the unfinished starting point:
  ```
  mvn spring-boot:run
  ```
  On boot you will see a startup banner:
  ```
  === signup-service started ===
  Taken usernames : [admin, guest, root, support]
  Register here   : http://localhost:8080/register
  Try the taken name 'admin' to see the unique-username error.
  ==============================
  ```
  Now open `http://localhost:8080/register` in a browser. The page does not render yet: it returns an HTTP 500 error, because the GET handler is still a stub that never puts a form object on the model for the template to bind to. The very first thing you wire up (task 6) fixes this and makes the blank form appear. Stop the app with Ctrl+C when you are ready to start.

## How the pieces fit together

The starter already contains every file and field you need, with the form logic removed. You will work across these files:

- `registration/RegistrationForm.java` holds the five form fields. You add the validation rules here.
- `registration/UsernameChecker.java` (interface) and `registration/InMemoryUsernameChecker.java` (its implementation) act as the "is this name taken" lookup, backed by a fixed set of names: `admin`, `root`, `guest`, `support`.
- `registration/validation/UniqueUsername.java` and `UniqueUsernameValidator.java` are your custom single-field rule.
- `registration/validation/PasswordsMatch.java` and `PasswordsMatchValidator.java` are your custom class-level rule.
- `web/RegistrationController.java` serves and processes the form.
- `resources/templates/register.html` is the form page.
- `resources/messages.properties` already contains all the message text, keyed by name. You point each rule at the right key; you do not write any message strings yourself. The keys are:
  ```
  user.username.required     user.username.duplicate
  user.email.required        user.email.invalid
  user.password.required     user.password.weak
  user.confirmPassword.required
  user.passwords.mismatch
  user.birthdate.required    user.birthdate.past
  ```

## LEARNER TODOs

1. **Add the built-in rules to the form.** In `RegistrationForm`, declare the constraints each field must satisfy. Require that `username`, `email`, `password`, and `confirmPassword` each hold real, non-whitespace text using the built-in not-blank constraint. Require that `email` additionally has a valid email-address shape using the built-in email-format constraint. Require that `birthdate` is present at all using the built-in not-null constraint. Point each constraint's message at the matching key in `messages.properties` (for example, the username not-blank rule points at `user.username.required`).

2. **Build the custom unique-username constraint.** This is the largest task, in three parts.
   - (a) In `InMemoryUsernameChecker`, fill in the method that reports whether a given name is already registered. Check the name against the fixed set of taken names, matching case-insensitively so `Admin` counts as a duplicate of `admin`, and treat a null name as not taken. This is the method the validator in part c will call.
   - (b) In `UniqueUsername.java`, turn the bare annotation into a real single-field constraint: declare it as a validation constraint pointed at `UniqueUsernameValidator`, restrict it so it can only sit on a single field, make it readable at runtime by reflection, and give it the three members every constraint annotation must expose (a message element defaulting to the duplicate-username key, a groups element, and a payload element). Then place this annotation on the `username` field in `RegistrationForm`.
   - (c) In `UniqueUsernameValidator.java`, implement the validator: it validates a single String value for the `@UniqueUsername` annotation. Have Spring hand it the username-lookup component through the constructor and hold on to it. In the check, treat a null or blank value as valid (the not-blank rule already handles emptiness) and otherwise report the name as valid only when the lookup says it is not already taken.

3. **Add the password-strength rule.** On the `password` field in `RegistrationForm`, add a built-in regular-expression constraint on top of the not-blank rule. Use this pattern, which requires at least eight characters including at least one lowercase letter, one uppercase letter, and one digit: `^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$`. Point its message at the weak-password key.

4. **Build the class-level passwords-match constraint.** This task has two parts.
   - (a) In `PasswordsMatch.java`, turn the bare annotation into a real class-level constraint: declare it as a validation constraint pointed at `PasswordsMatchValidator`, restrict it so it can only sit on a whole type rather than a single field (it needs to see two fields at once), make it readable at runtime by reflection, and give it the same three members (message defaulting to the passwords-mismatch key, groups, payload). Then place this finished annotation on the `RegistrationForm` class declaration itself, so the whole form is checked for matching passwords.
   - (b) In `PasswordsMatchValidator.java`, implement the validator: it validates the whole `RegistrationForm` object for the `@PasswordsMatch` annotation. Read the password and confirm-password values off the form; treat the form as valid when either value is null or when the two values are equal. When the two differ, report the form as invalid, and make the message attach to the `confirmPassword` field rather than to the whole form: turn off the default violation, then build a new violation from the passwords-mismatch message key, attach it to the `confirmPassword` property, and add it.

5. **Require the birthdate to be in the past.** On the `birthdate` field in `RegistrationForm`, add the built-in constraint that rejects today and any future date, on top of the not-null rule from task 1. Point its message at the past-birthdate key. Leave the existing date-format annotation in place; it is binding configuration that maps the form's date input to the field.

6. **Wire the controller.** This task has two parts in `RegistrationController`.
   - (a) In `showForm()`, place a fresh, empty `RegistrationForm` on the model under the attribute name `user`, so the template has an object to bind its fields to. The GET mapping is already in place.
   - (b) In `register()`, add the built-in annotation that triggers validation on the bound `RegistrationForm` parameter, then add a `BindingResult` parameter immediately after it to capture any failures. When there are errors, re-render the form by returning the `register` view. When there are none, follow the post-redirect-get pattern: stash the submitted username as a one-time flash attribute named `registeredUsername` using the redirect-attributes helper, then redirect the browser to `/register/success`. With the trigger in place, every rule you declared on the form runs on each submission.

   *Checkpoint:* after task 6(a), restart the app and open `http://localhost:8080/register`. The form now renders with all five inputs instead of returning an error. It does not validate yet, but it is visible.

7. **Render an error under each field.** In `register.html`, the form is already bound to the `user` object and each input is wired to its field. Directly after each of the five inputs (username, email, password, confirmPassword, birthdate), add an element that shows only when that specific field has a validation error and displays that field's error message. Use Thymeleaf's `#fields.hasErrors('fieldName')` to test whether a field has errors, and the `th:errors="*{fieldName}"` attribute to output its message, with the matching field name in both. The `.error` CSS class is already defined for styling the message in red.

   *Checkpoint:* after task 7, restart the app and submit the form with every field empty. A validation message now appears under each of the five fields, styled in red.

## Check your work

Run the app one final time:

```
mvn spring-boot:run
```

Then exercise the form at `http://localhost:8080/register`. You should see:

- Submitting the form with everything empty re-renders the page with a message under each field: `Username is required.`, `Email is required.`, `Password is required.` together with the password-strength message, `Please confirm your password.`, and `Date of birth is required.`
- Submitting with the username `admin` shows `That username is already taken.` under the username field.
- Submitting with an email such as `not-an-email` shows `Enter a valid email address.`, and a weak password such as `weak` shows `Password needs at least 8 characters with an uppercase letter, a lowercase letter, and a digit.`
- Submitting with a password and confirmation that do not match shows `Passwords do not match.` under the confirm-password field.
- Submitting with a birthdate of `2099-01-01` shows `Date of birth must be in the past.`
- Submitting a form where every field is valid redirects to `/register/success`, and the success page greets you: `Welcome, <your username>. Your account is ready.` Opening `/register/success` directly, with no submission, shows `No registration in progress.` instead.

When your form behaves this way, compare your work against the solution code and the solution video.

## Key Concepts

| Concept | What It Means |
|---------|---------------|
| Built-in constraints | Apply reusable Jakarta Validation rules such as `@NotBlank`, `@Email`, and `@Past` to form fields |
| `@Valid` and `BindingResult` | Trigger validation during form binding and capture its errors without leaving the controller flow |
| Custom field constraint | Pairs a constraint annotation with a `ConstraintValidator` that checks one field and can use Spring-managed dependencies |
| Class-level constraint | Validates related fields together by applying a rule to the whole form object |
| Property-node violation | Attaches a class-level validation failure to a specific field so the message renders beside that input |
| Thymeleaf field errors | Uses `#fields.hasErrors(...)` and `th:errors` to show bound validation messages in the form |

## Hints

- Message values wrapped in braces, such as `{user.username.required}`, are keys resolved from `messages.properties`.
- Let `@NotBlank` handle missing input in custom string validators; keep each custom rule focused on its own job.
- Place `BindingResult` immediately after the validated form parameter in the controller method.
- When checking password equality, attach the mismatch violation to `confirmPassword` so the learner sees it beside the confirmation field.
