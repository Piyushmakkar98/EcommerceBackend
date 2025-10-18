package com.example.ecom_cart.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ecom_cart.entity.CartItem;

public interface CartRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserId(Long userId);
}
