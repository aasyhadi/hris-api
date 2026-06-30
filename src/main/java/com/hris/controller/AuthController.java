package com.hris.controller;

import com.hris.dto.LoginRequest;
import com.hris.dto.RegisterRequest;
import com.hris.response.ApiResponse;
import com.hris.service.AuthService;
import com.hris.dto.AuthResponse;
import com.hris.dto.RefreshTokenRequest;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(
            AuthService service) {

        this.service = service;
    }

    @PostMapping("/register")
    public ApiResponse<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        return new ApiResponse<>(
                true,
                "Register success",
                service.register(request)
        );
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        return new ApiResponse<>(
                true,
                "Login success",
                service.login(request)
        );
    }

    @PostMapping("/refresh")
    public ApiResponse<AuthResponse> refreshToken(
            @RequestBody RefreshTokenRequest request
    ) {

        return new ApiResponse<>(
                true,
                "Token refreshed",
                service.refreshToken(request)
        );
    }

}