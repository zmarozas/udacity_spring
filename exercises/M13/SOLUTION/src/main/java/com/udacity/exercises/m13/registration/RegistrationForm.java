package com.udacity.exercises.m13.registration;

import java.time.LocalDate;

import com.udacity.exercises.m13.registration.validation.PasswordsMatch;
import com.udacity.exercises.m13.registration.validation.UniqueUsername;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import org.springframework.format.annotation.DateTimeFormat;

// TODO 4
@PasswordsMatch
public class RegistrationForm {

    // TODO 1
    // TODO 2
    @NotBlank(message = "{user.username.required}")
    @UniqueUsername
    private String username;

    // TODO 1
    @NotBlank(message = "{user.email.required}")
    @Email(message = "{user.email.invalid}")
    private String email;

    // TODO 1
    // TODO 3
    @NotBlank(message = "{user.password.required}")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$",
            message = "{user.password.weak}")
    private String password;

    // TODO 1
    @NotBlank(message = "{user.confirmPassword.required}")
    private String confirmPassword;

    // TODO 1
    // TODO 5
    @NotNull(message = "{user.birthdate.required}")
    @Past(message = "{user.birthdate.past}")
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
