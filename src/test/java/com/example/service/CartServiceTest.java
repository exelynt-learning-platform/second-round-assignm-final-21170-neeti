package com.example.service;

import com.example.dto.AddToCartRequest;
import com.example.entity.*;
import com.example.repository.*;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;
import java.util.ArrayList;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class CartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private CartServiceImpl cartService;

    public CartServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldAddProductToCart() {

        // GIVEN
        String email = "test@test.com";

        User user = User.builder().id(1L).email(email).build();
        Product product = Product.builder().id(1L).stockQuantity(10).price(100.0).build();

        AddToCartRequest request = new AddToCartRequest();
        request.setProductId(1L);
        request.setQuantity(2);

        Cart cart = Cart.builder()
                .user(user)
                .cartItems(new ArrayList<>())
                .build();

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(user));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(cartRepository.findByUser(user)).thenReturn(Optional.of(cart));
        when(cartRepository.save(any())).thenReturn(cart);

        // WHEN
        var response = cartService.addToCart(request, email);

        // THEN
        assertNotNull(response);
        assertEquals(1, response.getItems().size());

        verify(cartRepository, times(1)).save(any());
    }
}