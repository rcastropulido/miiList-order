package com.miiList.order.api.dto;

import java.util.List;

import org.springframework.stereotype.Component;
import com.miiList.order.domain.model.Order;

   
@Component
public class OrderMapper {

	public Order toDomain(OrderRequest dto) {
		return new Order(null, dto.items(), dto.total());
	}

	public OrderResponse toResponse(Order order) {
		return new OrderResponse(order.id(), order.items(), order.total());
	}
    public List<OrderResponse> toResponseList(List<Order> orders) {
    	return orders.stream()
			.map(this::toResponse)
			.toList();
    }
}