package com.example.app.controller;

import com.example.app.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String showRegisteredUsers(Model model) {
        model.addAttribute("users", userService.findAllUsers());
        return "users";
    }
}