package com.example.ecom_cart.dto;

public class CartResponse {
    private String message;

    public CartResponse() {}

    public CartResponse(String message) { this.message = message; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
