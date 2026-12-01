package com.example.demo.ProductController;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/Product")
public class Product {
    @GetMapping("/Product/Search")
    public String product(@RequestParam String name) {
        return "Search for a product:" + name;
    }
}