package com.udacity.exercises.m13.web;

import com.udacity.exercises.m13.registration.RegistrationForm;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegistrationController {

    // TODO 6
    @GetMapping("/register")
    public String showForm(Model model) {
        model.addAttribute("user", new RegistrationForm());
        return "register";
    }

    // TODO 6
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") RegistrationForm user,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "register";
        }
        redirectAttributes.addFlashAttribute("registeredUsername", user.getUsername());
        return "redirect:/register/success";
    }

    @GetMapping("/register/success")
    public String success() {
        return "success";
    }
}
