package com.marketplace.organicmarketplace.controller;

import com.marketplace.organicmarketplace.entity.AppUser;
import com.marketplace.organicmarketplace.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    @GetMapping("/register")
    public String registerForm() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           Model model) {

        String u = username == null ? "" : username.trim().toLowerCase();
        if (u.isBlank() || password == null || password.isBlank()) {
            model.addAttribute("error", "Username dhe password duhet te jene te plotesuara.");
            return "register";
        }

        if (userRepository.existsByUsername(u)) {
            model.addAttribute("error", "Ky username ekziston. Provo nje tjeter.");
            return "register";
        }

        AppUser user = new AppUser();
        user.setUsername(u);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setRole("ROLE_USER");

        userRepository.save(user);

        return "redirect:/login";
    }
}