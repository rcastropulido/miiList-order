package com.miiList.order.api.dto;

import java.util.List;

import com.miiList.order.domain.model.OrderItem;


public record OrderResponse(
	Long id,
    List<OrderItem> items,
    Double total
) {}