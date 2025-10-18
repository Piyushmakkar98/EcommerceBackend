package com.example.ecommercebackend.dto;


public class CartResponse {
    private String message;

    // No-arg constructor
    public CartResponse() {
    }

    // Constructor with message
    public CartResponse(String message) {
        this.message = message;
    }

    // Getter and Setter
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "CartResponse{" +
                "message='" + message + '\'' +
                '}';
    }
}
