package com.udacity.exercises.m13.web;

import com.udacity.exercises.m13.registration.RegistrationForm;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {

    // LEARNER_TODO 6: Wire the form's two request handlers.
    // (a) In showForm(), place an empty RegistrationForm on the model under the
    //     attribute name "user" (the template binds its fields to ${user}), so the
    //     blank form can render. The mapping for GET /register is already in place.
    // (b) In register(), validate the submitted form. Add the built-in annotation
    //     that triggers validation on the bound RegistrationForm parameter, and add
    //     a BindingResult parameter immediately after it to capture any constraint
    //     failures. When there are errors, re-render the form by returning the
    //     "register" view so the messages show. When there are none, follow the
    //     post-redirect-get pattern: stash the submitted username as a one-time
    //     flash attribute named "registeredUsername" using the Spring
    //     redirect-attributes helper, then redirect the browser to
    //     /register/success.
    @GetMapping("/register")
    public String showForm(Model model) {
        // Stub: no form object is placed on the model yet, so the form cannot bind
        // and the page fails to render until you wire this up.
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("user") RegistrationForm user) {
        // Stub: the form is bound but never validated, so every submission is
        // treated as successful and simply re-renders the form.
        return "register";
    }

    @GetMapping("/register/success")
    public String success() {
        return "success";
    }
}
