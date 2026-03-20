package com.miiList.order.domain.model;

import java.util.List;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;


public record Order(
	Long id,
	
	@NotEmpty(message = "PRODUCTS_EMPTY")
	List<OrderItem> items,
	
	@NotNull(message = "PRICE_EMPTY")
	@Min(value = 0, message = "PRICE_NEGATIVE")
	Double total
) {}
