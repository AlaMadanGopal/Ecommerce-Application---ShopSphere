package com.ecommerce.backend.DTO;

public class AuthResponse {

    private String message;
    private boolean success;
    private String token;


    public AuthResponse(String message, boolean success,String token) {
        this.token=token;
        this.message = message;
        this.success = success;
    }
    public AuthResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSuccess() {
        return success;
    }
    
    public String getToken() {
        return token;
    }
}