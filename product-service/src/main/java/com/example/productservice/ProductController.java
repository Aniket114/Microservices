package com.example.productservice;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id) {

        return new Product(
                id,
                "Laptop",
                50000
        );
    }
}