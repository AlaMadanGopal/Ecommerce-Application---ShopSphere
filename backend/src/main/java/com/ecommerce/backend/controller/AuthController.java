package com.ecommerce.backend.controller;

import com.ecommerce.backend.DTO.AuthResponse;
import com.ecommerce.backend.DTO.User;
import com.ecommerce.backend.service.AuthService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody User user) {
       AuthResponse response=authService.register(user.getUsername(), user.getPassword());
       if(response.isSuccess()){
        return ResponseEntity.ok(response);
       }
       return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody User user) {
       AuthResponse response=authService.login(user.getUsername(), user.getPassword());
       if(response.isSuccess()){
        return ResponseEntity.ok(response);
       }
       return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}