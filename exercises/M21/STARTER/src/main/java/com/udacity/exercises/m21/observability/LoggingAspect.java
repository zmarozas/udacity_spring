package com.udacity.exercises.m21.observability;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// LEARNER_TODO 7 (part a of b): Make this class an aspect and register it as a
// Spring-managed component so the framework applies its advice to the matched
// beans. (The same two markers go on the performance aspect in part b.)
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    // LEARNER_TODO 2: Run this method BEFORE every method on a service-stereotyped
    // bean.
    // (a) Add the advice type that fires the moment a matched method is entered,
    //     just ahead of its body, and give it a pointcut expression that matches any
    //     method declared on a class carrying the service stereotype.
    // (b) Give the method a parameter that hands you details of the call being
    //     intercepted (the one the advice framework supplies for this purpose), so
    //     part 3 can read from it. Then log the method name (a short signature of
    //     the call reads well).
    // LEARNER_TODO 3: Using the call-details parameter from TODO 2, pull out the
    // arguments the caller passed and include them in the same entry log, so the
    // learner can see what data went in.
    public void logMethodEntry() {
        // Stub: logs nothing yet, so no entry line appears until you add the advice.
    }

    // LEARNER_TODO 2 (continued): Also run a method AFTER a service method returns
    // successfully. Add the advice type that fires once a matched method completes
    // normally and exposes the value it handed back. Use the same service-bean
    // pointcut, bind that returned value into a parameter, and log that the call
    // completed along with what it returned.
    public void logMethodExit() {
        // Stub: logs nothing yet, so no exit line appears until you add the advice.
    }
}
