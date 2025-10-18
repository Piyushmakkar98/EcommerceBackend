package com.example.ecommercebackend.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ecommercebackend.entity.CartItem;

public interface CartRepository extends JpaRepository<CartItem, Long> {

    // Find all cart items for a given user
    List<CartItem> findByUserId(Long userId);
}
