package com.qlsp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam String username, @RequestParam String password) {
        if ("admin".equals(username) && "admin".equals(password)) {
            return "redirect:/admin";
        }

        if ("user".equals(username) && "user".equals(password)) {
            return "redirect:/user";
        }
        return "redirect:/notfound";
    }

    @GetMapping("/notfound")
    public String showNotFoundPage() {
        return "notfound";
    }
}