package com.example.ecommercebackend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.ecommercebackend.dto.CartRequest;
import com.example.ecommercebackend.dto.CartResponse;
import com.example.ecommercebackend.dto.UserIdRequest;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;


@RestController
public class CartController {

    private final RestTemplate restTemplate;

    public CartController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @PostMapping("/cart")
    public CartResponse addToCart(@RequestBody CartRequest request) {
        // Forward to microservice on port 9090
        String url = "http://localhost:6969/cart/add";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<CartRequest> httpEntity = new HttpEntity<>(request, headers);

        return restTemplate.postForObject(url, httpEntity, CartResponse.class);
    }
    



}
