package com.example.service;

import com.example.dto.PaymentRequest;
import com.example.entity.*;
import com.example.enums.OrderStatus;
import com.example.enums.PaymentStatus;
import com.example.exception.OrderNotFoundException;
import com.example.exception.UserNotFoundException;
import com.example.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    @Override
    public String processPayment(PaymentRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new OrderNotFoundException("Order not found"));

        //  Ensure user owns the order
        if (!order.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }

        //  Mock payment success
        Payment payment = Payment.builder()
                .paymentId(UUID.randomUUID().toString())
                .method(request.getMethod())
                .status(PaymentStatus.SUCCESS)
                .order(order)
                .build();

        paymentRepository.save(payment);

        //  Update order status
        order.setPaymentStatus(PaymentStatus.SUCCESS);
        order.setOrderStatus(OrderStatus.CONFIRMED);

        orderRepository.save(order);

        return "Payment successful";
    }
}