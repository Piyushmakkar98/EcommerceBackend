package com.example.ecommercebackend.controller;

import com.example.ecommercebackend.entity.User;
import com.example.ecommercebackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.ecommercebackend.security.JwtUtil;
import java.util.regex.Pattern;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepo;

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[!@#$%^&*(),.?\":{}|<>]).{6,}$");

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^[0-9]{10}$");
    


    @PostMapping("/signup")
    public String signup(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam String email,
                         @RequestParam(required = false) String address,
                         @RequestParam(required = false) String phone,
    					 @RequestParam String role){

        // Username check
        if (userRepo.findByUsername(username).isPresent()) {
            return "❌ Username already exists!";
        }

        // Email check
        if (userRepo.findByEmail(email).isPresent()) {
            return "❌ Email already registered!";
        }

        // Password validation
        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            return "❌ Password must be at least 6 characters and contain at least one special character!";
        }

        // Phone validation (only if provided)
        if (phone != null && !phone.isBlank() && !PHONE_PATTERN.matcher(phone).matches()) {
            return "❌ Phone number must be exactly 10 digits!";
        }

        // Create user
        User user = new User();
        user.setUsername(username);
        user.setPassword(password); // TODO: hash password later
        user.setEmail(email);
        user.setAddress(address);
        user.setPhone(phone);
        user.setRole(role);	

        // Save user
        userRepo.save(user);

        return "✅ Signup successful! Go to /products for accessing products info";
    }
    
    @DeleteMapping("/deleteUser")
    public String deleteUser(@RequestParam String email) {
        return userRepo.findByEmail(email)
                .map(user -> {
                    userRepo.delete(user);
                    return "User with email " + email + " deleted successfully.";
                })
                .orElse("User with email " + email + " not found.");
    }

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private JwtUtil jwtUtil;


    
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpServletResponse response) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Compare plaintext passwords
        if (!user.getPassword().equals(password)) {
            return "Invalid Password";
        }

        // Generate JWT
        String token = jwtUtil.generateToken(String.valueOf(user.getId()), user.getEmail(), user.getRole());


        // Store JWT in HTTP-only cookie
        Cookie cookie = new Cookie("jwt", token);
        cookie.setHttpOnly(true);
        cookie.setSecure(false); // true in HTTPS
        cookie.setPath("/");
        cookie.setMaxAge(60 * 60); // 1 hour
        response.addCookie(cookie);

        return "Login successful";
    }
    


    @GetMapping("/me")
    public Long getLoggedInUserId(@CookieValue(value = "jwt", required = false) String token) {
        if (token != null && jwtUtil.validateToken(token)) {
            String userIdStr = jwtUtil.extractUserId(token);
            return Long.valueOf(userIdStr); // convert String -> Long
        }
        throw new RuntimeException("User not logged in or token invalid");
    }



}
