package com.example.ecom_cart.Controller;


import org.springframework.web.bind.annotation.*;
import com.example.ecom_cart.dto.CartRequest;
import com.example.ecom_cart.dto.CartResponse;
import com.example.ecom_cart.entity.CartItem;

import com.example.ecom_cart.repository.CartRepository;

@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartRepository cartRepository;

    // Constructor injection (Spring will provide the instances)
    public CartController(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @PostMapping("/add")
    public CartResponse addToCart(@RequestBody CartRequest request) {
        // Brutal debug

        // Map DTO to entity
        CartItem item = new CartItem();
        item.setUserId(request.getUserId());
        item.setProductId(request.getProductId());
        item.setQuantity(request.getQuantity());

        // Save to database
        cartRepository.save(item);

        // Return response
        return new CartResponse("Product added to cart successfully!");
    }
//    
//    @GetMapping("/show")
//    public String showCartPage(@RequestParam Long userId, Model model) {
//        List<CartItem> cartItems = cartRepository.findByUserId(userId);
//        List<ProductWithQuantity> products = cartItems.stream()
//        	    .map(item -> new ProductWithQuantity(
//        	        productRepository.findById(item.getProductId()).orElse(null), 
//        	        item.getQuantity()
//        	    ))
//        	    .filter(p -> p.getProduct() != null)
//        	    .collect(Collectors.toList());
//
//        model.addAttribute("products", products);
//        return "cart"; // Thymeleaf template
//    }


    // Helper class to combine product + quantity
//    public static class ProductWithQuantity {
//        private final Product product;
//        private final int quantity;
//
//        public ProductWithQuantity(Product product, int quantity) {
//            this.product = product;
//            this.quantity = quantity;
//        }
//
//        public Product getProduct() { return product; }
//        public int getQuantity() { return quantity; }
//    }
}
