package com.miiList.order.api.dto;

import java.util.List;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;


public record OrderRequest(
	@NotEmpty(message = "PRODUCTS_EMPTY")
	List<Long> products,
	
	@NotNull(message = "PRICE_EMPTY")
	@Min(value = 0, message = "PRICE_NEGATIVE")
	Double total
) {}