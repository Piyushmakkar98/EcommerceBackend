package com.example.ecommercebackend.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.ecommercebackend.entity.CartItem;
import com.example.ecommercebackend.entity.Product;
import com.example.ecommercebackend.repository.CartRepository;
import com.example.ecommercebackend.repository.ProductRepository;

@Controller
public class CartFEController {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartFEController(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    @GetMapping("/cart/show")
    public String showCartPage(@RequestParam Long userId, Model model) {
        List<CartItem> cartItems = cartRepository.findByUserId(userId);

        List<ProductWithQuantity> products = cartItems.stream()
                .map(item -> new ProductWithQuantity(
                        productRepository.findById(item.getProductId()).orElse(null),
                        item.getQuantity()
                ))
                .filter(pwq -> pwq.getProduct() != null)
                .collect(Collectors.toList());

        model.addAttribute("products", products);
        return "cart"; // Thymeleaf template in 8080
    }

    public static class ProductWithQuantity {
        private final Product product;
        private final int quantity;

        public ProductWithQuantity(Product product, int quantity) {
            this.product = product;
            this.quantity = quantity;
        }

        public Product getProduct() { return product; }
        public int getQuantity() { return quantity; }
    }
}
