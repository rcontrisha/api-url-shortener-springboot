package com.example.api_url_shortener_springboot.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.api_url_shortener_springboot.dto.request.LoginRequest;
import com.example.api_url_shortener_springboot.dto.request.RegisterRequest;
import com.example.api_url_shortener_springboot.dto.response.ApiResponse;
import com.example.api_url_shortener_springboot.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> authenticateUser(@RequestBody LoginRequest request) {
        String token = authService.loginUser(request);
        return ResponseEntity.ok(ApiResponse.success("Login berhasil", token));
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> registerUser(@Valid @RequestBody RegisterRequest request) {
        authService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Register berhasil"));
    }
}