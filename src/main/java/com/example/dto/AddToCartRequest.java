package com.example.dto;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entity.CartItem;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data
public class AddToCartRequest {

	    @NotNull
	    private Long productId;

	    @Min(1)
	    private Integer quantity;
}