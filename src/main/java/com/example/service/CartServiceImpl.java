package com.example.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.example.dto.AddToCartRequest;
import com.example.dto.CartItemResponse;
import com.example.dto.CartResponse;
import com.example.entity.Cart;
import com.example.entity.CartItem;
import com.example.entity.Product;
import com.example.entity.User;
import com.example.exception.BadRequestException;
import com.example.exception.ProductNotFoundException;
import com.example.exception.UserNotFoundException;
import com.example.repository.CartRepository;
import com.example.repository.ProductRepository;
import com.example.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

	    private final CartRepository cartRepository;
	    private final ProductRepository productRepository;
	    private final UserRepository userRepository;

	    @Override
	    public CartResponse addToCart(AddToCartRequest request, String email) {

	        User user = userRepository.findByEmail(email)
	        		.orElseThrow(() -> new UserNotFoundException("User not found"));
	        
	        Product product = productRepository.findById(request.getProductId())
	        		.orElseThrow(() -> new ProductNotFoundException("Product not found"));
	        
	        //  Stock validation
	        if (product.getStockQuantity() < request.getQuantity()) {
	        	throw new BadRequestException("Not enough stock");
	        	}

	        Cart cart = cartRepository.findByUser(user)
	                .orElseGet(() -> {
	                    Cart newCart = Cart.builder()
	                            .user(user)
	                            .cartItems(new ArrayList<>())
	                            .build();
	                    return cartRepository.save(newCart);
	                });

	        // Check if product already exists in cart
	        CartItem existingItem = cart.getCartItems().stream()
	                .filter(item -> item.getProduct().getId().equals(product.getId()))
	                .findFirst()
	                .orElse(null);

	        if (existingItem != null) {
	            existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
	        } else {
	            CartItem item = CartItem.builder()
	                    .product(product)
	                    .quantity(request.getQuantity())
	                    .cart(cart)
	                    .build();

	            cart.getCartItems().add(item);
	        }

	        return mapToResponse(cartRepository.save(cart));
	    }

	    @Override
	    public CartResponse getCart(String email) {

	        User user = userRepository.findByEmail(email)
	                .orElseThrow(() -> new UserNotFoundException("User not found"));

	        Cart cart = cartRepository.findByUser(user)
	                .orElseThrow(() -> new BadRequestException("Cart not found"));

	        return mapToResponse(cart);
	    }

	    @Override
	    public void removeFromCart(Long cartItemId, String email) {

	        User user = userRepository.findByEmail(email)
	                .orElseThrow(() -> new UserNotFoundException("User not found"));

	        Cart cart = cartRepository.findByUser(user)
	                .orElseThrow(() -> new BadRequestException("Cart not found"));

	        boolean removed = cart.getCartItems()
	                .removeIf(item -> item.getId().equals(cartItemId));

	        if (!removed) {
	            throw new BadRequestException("Cart item not found");
	        }

	        cartRepository.save(cart);
	    }

	    //  Mapper
	    private CartResponse mapToResponse(Cart cart) {

	        return CartResponse.builder()
	                .cartId(cart.getId())
	                .items(cart.getCartItems().stream()
	                        .map(item -> CartItemResponse.builder()
	                                .productId(item.getProduct().getId())
	                                .productName(item.getProduct().getName())
	                                .quantity(item.getQuantity())
	                                .price(item.getProduct().getPrice())
	                                .build())
	                        .toList())
	                .build();
	    }
	}


