package com.maplewood.classroom.controller;

import com.maplewood.classroom.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final AuthService auth;

    public AuthController(AuthService auth) {
        this.auth = auth;
    }

    public record LoginRequest(String email, String password) {}

    public record LoginResponse(String token) {}

    @PostMapping("/auth/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return new LoginResponse(auth.login(request.email(), request.password()));
    }
}
