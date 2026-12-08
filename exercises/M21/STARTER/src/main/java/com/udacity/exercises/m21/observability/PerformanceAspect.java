package com.udacity.exercises.m21.observability;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// LEARNER_TODO 7 (part b of b): Make this class an aspect and register it as a
// Spring-managed component too, so its timing advice is applied to the matched
// methods.
public class PerformanceAspect {

    private static final Logger log = LoggerFactory.getLogger(PerformanceAspect.class);

    // LEARNER_TODO 4: Wrap every method that carries the timing marker so you can
    // time it from the outside.
    // (a) Add the advice type that surrounds a method call (the one that runs your
    //     code on entry and again on exit, and controls whether the target even
    //     runs). Its pointcut should match methods that carry the Timed marker. In
    //     that same pointcut expression, capture the matched Timed instance and bind
    //     it to a method parameter (the binding is declared in the pointcut, not by
    //     decorating the parameter) so you can read its threshold.
    // (b) Because the wrapped call may throw any checked exception, declare this
    //     method so those exceptions can propagate, and return the value the
    //     wrapped call produced.
    // LEARNER_TODO 5: Inside the advice, run the wrapped target through the handle
    // the surrounding-advice framework gives you (the one whose "proceed" call
    // executes the real method and returns its result). Measure how long that call
    // takes, compare the elapsed time against the threshold carried by the Timed
    // instance, and log a warning when it is exceeded. Return the wrapped call's
    // result either way.
    public Object measureExecutionTime() {
        // Stub: never wraps or times anything, so no timing line appears until you
        // add the surrounding advice.
        return null;
    }
}
