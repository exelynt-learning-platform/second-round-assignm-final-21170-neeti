package com.example.service;

import com.example.dto.PaymentRequest;

public interface PaymentService {

    String processPayment(PaymentRequest request, String email);
}