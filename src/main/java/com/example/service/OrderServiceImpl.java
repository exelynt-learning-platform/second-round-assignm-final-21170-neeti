package com.example.service;

import com.example.dto.OrderResponse;
import com.example.entity.*;
import com.example.enums.OrderStatus;
import com.example.enums.PaymentStatus;
import com.example.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    @Override
    public OrderResponse createOrder(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart is empty"));

        double total = 0;

        // Stock validation + deduction
        for (CartItem item : cart.getCartItems()) {

            Product product = item.getProduct();

            if (product.getStockQuantity() < item.getQuantity()) {
                throw new RuntimeException("Stock not available for " + product.getName());
            }

            product.setStockQuantity(
                    product.getStockQuantity() - item.getQuantity()
            );

            productRepository.save(product);

            total += product.getPrice() * item.getQuantity();
        }

        
        List<OrderItem> orderItems = cart.getCartItems().stream()
                .map(item -> OrderItem.builder()
                        .product(item.getProduct())   
                        .quantity(item.getQuantity())
                        .price(item.getProduct().getPrice())
                        .build())
                .collect(Collectors.toList());

        // Create Order
        Order order = Order.builder()
                .user(user)
                .orderItems(orderItems)
                .totalAmount(total)
                .orderStatus(OrderStatus.PENDING)
                .paymentStatus(PaymentStatus.PENDING)
                .build();

        Order savedOrder = orderRepository.save(order);

        // Clear cart
        cart.getCartItems().clear();
        cartRepository.save(cart);

        return OrderResponse.builder()
                .orderId(savedOrder.getId())
                .totalAmount(total)
                .status(savedOrder.getOrderStatus().name())
                .build();
    }

    @Override
    public List<OrderResponse> getUserOrders(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return orderRepository.findByUser(user)
                .stream()
                .map(order -> OrderResponse.builder()
                        .orderId(order.getId())
                        .totalAmount(order.getTotalAmount())
                        .status(order.getOrderStatus().name())
                        .build())
                .collect(Collectors.toList());
    }
}