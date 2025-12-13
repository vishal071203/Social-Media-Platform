package com.socialmedia.user.controller;

import com.socialmedia.user.dto.*;
import com.socialmedia.user.model.User;
import com.socialmedia.user.security.JwtService;
import com.socialmedia.user.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private UserService userService;
    private JwtService jwtService;
    private BCryptPasswordEncoder encoder;

    public AuthController(UserService userService, JwtService jwtService, BCryptPasswordEncoder encoder) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.encoder = encoder;
    }

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        User user = userService.findByUsername(request.getUsername());

        if (user == null || !encoder.matches(request.getPassword(), user.getPassword())) {
            return new AuthResponse("INVALID");
        }

        String token = jwtService.generate(user.getUsername());

        return new AuthResponse(token);
    }
}
