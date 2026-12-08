package com.udacity.exercises.m5.user;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserContext userContext;

    // TODO 5
    public UserController(UserContext userContext) {
        this.userContext = userContext;
    }

    // TODO 5
    @GetMapping("/user")
    public String currentUser() {
        return "Handling request for correlationId=" + userContext.getCorrelationId();
    }
}
