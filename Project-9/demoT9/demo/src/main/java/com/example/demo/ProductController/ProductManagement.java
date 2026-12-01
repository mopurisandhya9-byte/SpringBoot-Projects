package com.example.demo.ProductController;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class ProductManagement {

    @GetMapping("/products")
    public String getAllProducts() {
        return "Displaying all products";
    }

    @GetMapping("/products/{id}")
    public String getProductById(@PathVariable int id) {
        return "Displaying product with ID: " + id;
    }

    @PostMapping("/products")
    public String addProduct(@RequestBody String product) {
        return "Product added successfully: " + product;
    }

    @PutMapping("/products/{id}")
    public String updateProduct(@PathVariable int id,
            @RequestBody String product) {
        return "Product with ID " + id + " updated successfully: " + product;
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id) {
        return "Product with ID " + id + " deleted successfully";
    }
}