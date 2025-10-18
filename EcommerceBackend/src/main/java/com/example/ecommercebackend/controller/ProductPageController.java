package com.example.ecommercebackend.controller;

import com.example.ecommercebackend.entity.Product;
import com.example.ecommercebackend.repository.ProductRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductPageController {

    private final ProductRepository productRepository;

    public ProductPageController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET /products  (optional: ?category=electronics&order=asc|desc)
    @GetMapping("/products")
    public String productsPage(
            @RequestParam(required = false) String category,
            @RequestParam(required = false, defaultValue = "asc") String order,
            Model model) {

        List<Product> products;

        if (category != null && !category.isBlank()) {
            // category filter + optional sort
            if ("desc".equalsIgnoreCase(order)) {
                products = productRepository.findByCategoryIgnoreCaseOrderByPriceDesc(category);
            } else {
                products = productRepository.findByCategoryIgnoreCaseOrderByPriceAsc(category);
            }
        } else {
            // no category filter, just sort by price
            if ("desc".equalsIgnoreCase(order)) {
                products = productRepository.findAllByOrderByPriceDesc();
            } else {
                products = productRepository.findAllByOrderByPriceAsc();
            }
        }

        model.addAttribute("products", products);
        model.addAttribute("category", category == null ? "" : category);
        model.addAttribute("order", order == null ? "asc" : order.toLowerCase());
        return "products"; // src/main/resources/templates/products.html
    }
    
    @GetMapping("/products/add")
    public String showAddProductPage() {
        return "add-product"; // Thymeleaf template name (add-product.html)
    }
    
 // Show update form
    @GetMapping("/products/update/{id}")
    public String showUpdateForm(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product ID: " + id));
        model.addAttribute("product", product);
        return "updateProduct"; // updateProduct.html
    }



    // Handle form submission
    @PostMapping("/products/update")
    public String updateProduct(@RequestParam Long id,
                                @RequestParam String name,
                                @RequestParam String description,
                                @RequestParam Double price,
                                @RequestParam String category,
                                @RequestParam String imageUrl) {

        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product ID: " + id));

        existing.setName(name);
        existing.setDescription(description);
        existing.setPrice(price);
        existing.setCategory(category);
        existing.setImageUrl(imageUrl);

        productRepository.save(existing);

        return "redirect:/products"; // redirect after update
    }

}
