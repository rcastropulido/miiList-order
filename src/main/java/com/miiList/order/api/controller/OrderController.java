package com.miiList.order.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.miiList.order.domain.model.Order;
import com.miiList.order.domain.port.in.IOrderService;

import com.miiList.order.api.contract.IOrderApi;
import com.miiList.order.api.dto.OrderRequest;
import com.miiList.order.api.dto.OrderResponse;
import com.miiList.order.api.dto.OrderMapper;


@RestController
public class OrderController implements IOrderApi {
	
	private final IOrderService orderService;
	private final OrderMapper orderMapper;

	public OrderController(IOrderService orderService, OrderMapper orderMapper) {
	    this.orderService = orderService;
	    this.orderMapper = orderMapper;
	}	
	
	
	@Override
	public 	List<OrderResponse> orders() {
		return orderMapper.toResponseList(orderService.orders());
	}
	
	@Override
	public ResponseEntity<Void> deleteOrder(Long id) {
		orderService.deleteOrder(id); 
		return ResponseEntity.noContent().build();
	}
	
	@Override
	public ResponseEntity<OrderResponse> addOrder(OrderRequest order) {
		Order newOrder = orderService.addOrder(orderMapper.toDomain(order));
		return ResponseEntity.ok(orderMapper.toResponse(newOrder));
	}
}