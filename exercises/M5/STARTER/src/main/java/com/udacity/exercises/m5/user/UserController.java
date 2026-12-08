package com.udacity.exercises.m5.user;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    // LEARNER_TODO 5: Finish wiring this controller so it exposes the request
    // context over HTTP:
    // (a) Declare a field to hold the current request's UserContext, and let the
    //     container supply it through a constructor.
    // (b) Add a handler mapped to an HTTP GET at the path "/user" that returns a
    //     short string containing the current request's correlation id (read it
    //     from the injected UserContext).
}
