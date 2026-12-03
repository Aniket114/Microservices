package com.example.orderservice;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final RestClient restClient;

    public OrderController(RestClient restClient) {
        this.restClient = restClient;
    }

    @GetMapping("/{productId}")
    public String createOrder(@PathVariable Long productId) {

        ProductResponse product = restClient.get()
                .uri("http://localhost:8081/api/products/{id}", productId)
                .retrieve()
                .body(ProductResponse.class);

        return "Order created for product: "
                + product.getName()
                + " | Price: "
                + product.getPrice();
    }
}