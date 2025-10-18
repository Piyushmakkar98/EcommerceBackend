package com.example.ecommercebackend.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.*;


@Component
public class JwtUtil {

    private static final String SECRET = "mysecretkeymysecretkeymysecretkey123"; // >=32 chars
    private static final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour

    private final Key key = Keys.hmacShaKeyFor(SECRET.getBytes());

    // Generate token with id, email, role
    public String generateToken(String userId, String email, String role) {
        return Jwts.builder()
                .setSubject(email)         // main identifier
                .claim("id", userId)       // custom claim: userId
                .claim("role", role)       // custom claim: role
                .setIssuedAt(new Date())   // iat
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // exp
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractEmail(String token) {
        return parseClaims(token).getSubject();
    }

    public String extractRole(String token) {
        return parseClaims(token).get("role", String.class);
    }

    public String extractUserId(String token) {
        return parseClaims(token).get("id", String.class);
    }

    public boolean validateToken(String token) {
        try {
            parseClaims(token);
            return true;
        } catch (JwtException e) {
            return false;
        }
    }

    private Claims parseClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    
}
