package com.chatgpt.backend.controller;

import com.chatgpt.backend.dto.LoginRequest;
import com.chatgpt.backend.model.User;
import com.chatgpt.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return authService.register(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest request) {
        System.out.println("Abahy");
        return authService.login(request.getUsername(), request.getPassword());
    }
}