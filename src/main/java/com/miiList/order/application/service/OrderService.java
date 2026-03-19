package com.miiList.order.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.miiList.common.domain.exception.NotFoundException;
import com.miiList.order.domain.model.Order;
import com.miiList.order.domain.port.in.IOrderService;
import com.miiList.order.domain.port.out.IOrderRepository;



@Service
public class OrderService implements IOrderService {
	
	private final IOrderRepository orderRepository;

	public OrderService(IOrderRepository orderRepository) {
	    this.orderRepository = orderRepository;
	}
	
	
	@Override
	public List<Order> orders() {
		return orderRepository.findAll();
	}
	
	@Override
	public void deleteOrder(Long id) {
		if (orderRepository.findById(id).isEmpty()) {
			throw new NotFoundException("Order " + id + " not found");
		}
		
		orderRepository.deleteById(id);
	}
	
	@Override
	public Order addOrder(Order order) {
		return orderRepository.save(order);
	}
}