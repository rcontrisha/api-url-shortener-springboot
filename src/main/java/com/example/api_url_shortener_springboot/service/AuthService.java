package com.example.api_url_shortener_springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.api_url_shortener_springboot.dto.request.LoginRequest;
import com.example.api_url_shortener_springboot.dto.request.RegisterRequest;
import com.example.api_url_shortener_springboot.model.User;
import com.example.api_url_shortener_springboot.repository.AuthRepository;
import com.example.api_url_shortener_springboot.utils.JwtUtil;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final AuthRepository authRepository;

    @Autowired
    JwtUtil jwtUtil;

    public AuthService(AuthRepository userRepository, PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
        this.authRepository = userRepository;
    }

    public String loginUser(LoginRequest request) {
        User user = authRepository.findByEmail(request.email())
                .orElseThrow(() -> new BadCredentialsException("Wrong email or password."));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new BadCredentialsException("Wrong email or password.");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return token;
    }

    public void createUser(RegisterRequest request) {
        if (authRepository.findByEmail(request.email()).isPresent()) {
            throw new IllegalArgumentException("Email has been already used.");
        }

        User user = new User();
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));

        authRepository.save(user);
    }
}
