package com.example.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CartItemResponse {

    private Long productId;
    private String productName;
    private Integer quantity;
    private Double price;
}