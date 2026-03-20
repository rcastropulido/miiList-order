package com.miiList.order.domain.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;



public record OrderItem (
	Long id,
	
	@NotNull(message = "DESCRIPTION_EMPTY")
	String description,
	
	@Min(value = 1, message = "QUANTITY_INVALID")
	Integer quantity,
	
	@NotNull(message = "PRICE_EMPTY")
	@Min(value = 0, message = "PRICE_NEGATIVE")
	Double unitPrice	
) {}
