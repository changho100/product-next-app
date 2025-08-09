package com.example.product.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.product.entity.Product;
import com.example.product.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
    // This class will handle product-related requests
    // For example, methods to create, read, update, and delete products will be added here

    private final ProductService productService = new ProductService();
    
    // Example method to get all products
    @GetMapping
    public List<Product> getAllProducts() {
        // Logic to retrieve all products from the database
        return productService.getAllProducts();
    }

    // Example method to add a new product\
    @RequestMapping("/add")
    public Product addProduct(Product product) {
        // Logic to save the product to the database
        return product;
    }

    // Additional methods for updating and deleting products can be added here  
}
