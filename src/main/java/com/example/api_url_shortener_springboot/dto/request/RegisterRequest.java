package com.example.api_url_shortener_springboot.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank(message = "Email must be filled")
    @Email(message = "Invalid email format.")
    String email,

    @NotBlank(message = "Password must be filled.")
    @Size(min = 8, message = "Password required at least 8 character")
    String password
){} 
