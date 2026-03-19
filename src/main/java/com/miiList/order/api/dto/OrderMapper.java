package com.miiList.order.api.dto;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import com.miiList.order.domain.model.Order;

   
@Component
public class OrderMapper {

	public Order toDomain(OrderRequest dto) {
		return new Order(null, dto.products(), dto.total());
	}

	public OrderResponse toResponse(Order order) {
		return new OrderResponse(order.id(), order.products(), order.total());
	}
    public List<OrderResponse> toResponseList(List<Order> orders) {
    	return orders.stream()
			.map(this::toResponse)
			.collect(Collectors.toList());
    }
}