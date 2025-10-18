package com.example.ecommercebackend.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true, nullable=false)
    private String username;

    @Column(nullable=false)
    private String password;

    @Column(nullable=false, unique=true)
    private String email;

    private String address;
    private String phone;

    // cart: productId -> quantity
    @ElementCollection
    @CollectionTable(name="user_cart", joinColumns=@JoinColumn(name="user_id"))
    @MapKeyColumn(name="product_id")
    @Column(name="quantity")
    private Map<Long, Integer> cart = new HashMap<>();

    // ✅ Single role (USER / ADMIN etc.)
    @Column(nullable = false)
    private String role;

    // Getters and Setters
    public Long getId() { return id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Map<Long, Integer> getCart() { return cart; }
    public void setCart(Map<Long, Integer> cart) { this.cart = cart; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
