package com.example.service;

import com.example.dto.AddToCartRequest;
import com.example.dto.CartResponse;

public interface CartService {


	    CartResponse addToCart(AddToCartRequest request, String userEmail);

	    CartResponse getCart(String userEmail);

	    void removeFromCart(Long cartItemId, String userEmail);
	
}
