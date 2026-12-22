package com.example.api_url_shortener_springboot.dto.request;

public record LoginRequest(
    String email,
    String password
){} 