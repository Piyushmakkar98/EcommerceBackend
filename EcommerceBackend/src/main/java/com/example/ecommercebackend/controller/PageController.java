package com.example.ecommercebackend.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.example.ecommercebackend.repository.UserRepository;
import com.example.ecommercebackend.entity.User;
import org.springframework.ui.Model;

@Controller
public class PageController {
	
    private final UserRepository userRepo;
    public PageController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @GetMapping("/")
    public String redirectToSignup() {
        return "redirect:/signup";
    }
	
    @GetMapping("/signup")
    public String signupPage() {
        return "signup";  // renders signup.html in /templates/
    }
    @GetMapping("/login")
    public String loginPage() {
        return "login";  // renders signup.html in /templates/
    }
    
    @GetMapping("/getAllUsers")
    public String getAllUsers(Model model) {
        List<User> users = userRepo.findAll();   // fetch from DB
        model.addAttribute("users", users);      // put into the "bag"
        return "users";  // Thymeleaf page: users.html
    }
    
    @GetMapping("/updateUser")
    public String showUpdateForm() {
        return "updateUser";  // updateUser.html page
    }

    @PostMapping("/updateUser")
    public String updateUser(@RequestParam String email,
                             @RequestParam String username,
                             @RequestParam String password,
                             @RequestParam String address,
                             @RequestParam String phone,
                             @RequestParam String role,
                             Model model) {

        return userRepo.findByEmail(email)
                .map(user -> {
                    user.setUsername(username);
                    user.setPassword(password);
                    user.setAddress(address);
                    user.setPhone(phone);
                    user.setRole(role);
                    userRepo.save(user);
                    model.addAttribute("message", "User updated successfully!");
                    return "updateUser";
                })
                .orElseGet(() -> {
                    model.addAttribute("message", "User not found!");
                    return "updateUser";
                });
    }
}
