package com.udacity.exercises.m19.info;

import org.springframework.stereotype.Component;

// LEARNER_TODO 4: Surface static build metadata through the /actuator/info endpoint by
// writing a custom info contributor.
// (a) Make this class implement Actuator's info-contributor contract (the single-method
//     interface that receives an info builder to populate). Implement that method.
// (b) Inside it, attach a "build" entry holding a few key/value pairs of build metadata
//     (for example the application name, a version, a build timestamp, and an owning team).
//     The exact values to use are in instructions.md.
// Because this is a Spring component, Actuator discovers it automatically and merges what
// you add into the info endpoint's response.
@Component
public class BuildMetadataInfoContributor {

}
