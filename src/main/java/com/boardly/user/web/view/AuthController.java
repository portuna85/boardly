// src/main/java/com/boardly/user/web/view/AuthController.java
package com.boardly.user.web.view;

import com.boardly.user.service.UserService;
import com.boardly.user.web.view.dto.SignupForm;
import com.boardly.user.web.view.dto.SignupRequest;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserService userService;
    public AuthController(UserService userService) { this.userService = userService; }
    @GetMapping("/login")
    public String loginPage() { return "login"; }

    @GetMapping("/signup")
    public String signupForm(Model model) {
        model.addAttribute("form", new SignupForm());
        return "signup";
    }

    @PostMapping("/signup")
    public String signupSubmit(@Valid @ModelAttribute("form") SignupForm form,
                               BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "signup";
        }
        try {
            userService.signup(new SignupRequest(
                    form.getUsername(), form.getPassword(), form.getNickname(), form.getEmail()
            ));
        } catch (IllegalArgumentException e) {
            bindingResult.reject("signup.global", e.getMessage());
            return "signup";
        }
        return "redirect:/login";
    }
}
