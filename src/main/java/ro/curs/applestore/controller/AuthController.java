package ro.curs.applestore.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ro.curs.applestore.dto.RegisterForm;
import ro.curs.applestore.service.UserService;

@Controller
public class AuthController {

    public final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return "auth/register";
    }
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("registerForm")RegisterForm form, BindingResult errors) {
        if(form.getEmail() == null && userService.emailExists(form.getEmail())) {
            errors.rejectValue("email", "duplicate", "This email is already registered.");
        }
        if(form.getPassword() != null
                        && !form.getPassword().equals(form.getConfirmPassword())) {
            errors.rejectValue("confirmPassword", "mismatch", "Passwords do not match.");
        }
        if(errors.hasErrors()) {
            return "auth/register";
        }
        userService.register(form);
        return "redirect:/login?registered";
    }
}
