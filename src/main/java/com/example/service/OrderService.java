package com.example.service;

import java.util.List;

import com.example.dto.OrderResponse;

public interface OrderService {
	OrderResponse createOrder(String email);

    List<OrderResponse> getUserOrders(String email);
}
