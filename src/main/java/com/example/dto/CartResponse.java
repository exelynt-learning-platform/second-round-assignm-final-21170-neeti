package com.example.dto;

import java.util.List;

import lombok.Builder;
import lombok.Data;
@Data
@Builder
public class CartResponse {


	    private Long cartId;
	    private List<CartItemResponse> items;
	}

