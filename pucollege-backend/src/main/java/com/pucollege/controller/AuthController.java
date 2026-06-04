package com.pucollege.controller;

import com.pucollege.dto.AuthResponse;
import com.pucollege.dto.LoginRequest;
import com.pucollege.entity.User;
import com.pucollege.repository.UserRepository;
import com.pucollege.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public AuthResponse login(
            @RequestBody LoginRequest request
    ) {

        User user = repository.findByUsername(
                request.getUsername()
        ).orElseThrow();

        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!passwordMatches) {
            throw new RuntimeException("Invalid Password");
        }

        String token =
                jwtUtil.generateToken(user.getUsername());

        return new AuthResponse(token);
    }
}