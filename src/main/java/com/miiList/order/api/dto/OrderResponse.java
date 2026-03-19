package com.miiList.order.api.dto;

import java.util.List;

public record OrderResponse(
	Long id,
    List<Long> products,
    Double total
) {}