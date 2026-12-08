package com.udacity.exercises.m21.observability;

// LEARNER_TODO 1: Turn this bare annotation into a marker the performance aspect
// can find on a method while the program runs.
// (a) Restrict where it can be placed so it applies only to a method.
// (b) Make it survive into the running program so the aspect can read it by
//     reflection at runtime. The default keeps annotations out of the running
//     program, which is why a plain marker would be invisible to the aspect.
// The threshold member below is already provided so the services and the aspect
// compile against it; leave it as-is and add the two meta-annotations described
// above.
public @interface Timed {

    long thresholdMillis() default 100;
}
