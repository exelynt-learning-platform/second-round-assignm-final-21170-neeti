package com.example.controller;

import com.example.dto.PaymentRequest;
import com.example.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public String pay(@RequestBody PaymentRequest request,
                      Authentication authentication) {

        return paymentService.processPayment(request, authentication.getName());
    }
}