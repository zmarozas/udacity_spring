package com.udacity.exercises.m7.web;

// LEARNER_TODO 3: Make this class a web endpoint that greets the caller and tells
// them which environment the service is running in. Once the web starter is on the
// classpath (see the pom task):
// (a) Mark the class as a REST-style web controller so the container registers its
//     methods as HTTP handlers that write their return value straight to the response body.
// (b) Have Spring supply the application's Environment through the constructor, the
//     same way StartupRunner does, so you can read the active profile and the
//     application name from it.
// (c) Map the hello() method below to an HTTP GET at the path "/hello", and return a
//     short greeting that names the active environment instead of the placeholder.
// Add the matching imports once the web starter is on the classpath.
public class HelloController {

    public String hello() {
        return "TODO: not implemented yet";
    }
}
