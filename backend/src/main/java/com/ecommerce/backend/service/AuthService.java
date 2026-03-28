package com.ecommerce.backend.service;

import com.ecommerce.backend.DTO.AuthResponse;

public interface AuthService {
    AuthResponse login(String username, String password);
    AuthResponse register(String username, String password);
}