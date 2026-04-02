package com.example.controller;

import com.example.dto.OrderResponse;
import com.example.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Create Order
    @PostMapping
    public OrderResponse createOrder(Authentication authentication) {
        return orderService.createOrder(authentication.getName());
    }

    // Get My Orders
    @GetMapping
    public List<OrderResponse> getOrders(Authentication authentication) {
        return orderService.getUserOrders(authentication.getName());
    }
}