package com.example.controller;

import com.example.dto.AddToCartRequest;
import com.example.dto.CartResponse;
import com.example.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    // Add to Cart
    @PostMapping("/add")
    public CartResponse addToCart(@RequestBody @Valid AddToCartRequest request,
                                 Authentication authentication) {

        return cartService.addToCart(request, authentication.getName());
    }

    // Get Cart
    @GetMapping
    public CartResponse getCart(Authentication authentication) {
        return cartService.getCart(authentication.getName());
    }

    // Remove Item
    @DeleteMapping("/{cartItemId}")
    public String removeFromCart(@PathVariable Long cartItemId,
                                 Authentication authentication) {

        cartService.removeFromCart(cartItemId, authentication.getName());
        return "Item removed from cart";
    }
}