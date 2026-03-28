package com.ecommerce.backend.service.impl;
import com.ecommerce.backend.entity.User;
import com.ecommerce.backend.DTO.AuthResponse;
import com.ecommerce.backend.repository.UserRepository;
import com.ecommerce.backend.service.AuthService;
import com.ecommerce.backend.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    public AuthServiceImpl(UserRepository userRepository,PasswordEncoder passwordEncoder){
        this.userRepository=userRepository;
        this.passwordEncoder=passwordEncoder;
    }
    @Override
    public AuthResponse register(String username, String password) {

        if (userRepository.findByUsername(username) != null) {
            return new AuthResponse("Username already taken", false);
        }
        User user=new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        userRepository.save(user);
        String token = jwtUtil.generateToken(user.getId());
        return new AuthResponse("Registration Successful", true,token);
    }
    @Override
    public AuthResponse login(String username, String password) {
        User user=userRepository.findByUsername(username);
        if (user == null) {
        return new AuthResponse("User not found", false);
    }
    if (passwordEncoder.matches(password,user.getPassword())) {
        String token = jwtUtil.generateToken(user.getId());
        return new AuthResponse("Login Successful", true,token);
    } else {
        return new AuthResponse("Invalid Credentials", false);
    }
        

        
    }
}