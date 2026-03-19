package com.miiList.order.domain.port.in;

import com.miiList.order.domain.model.Order;

import java.util.List;


public interface IOrderService {
	
	Order addOrder(Order order);
	
    List<Order> orders();
    
    void deleteOrder(Long id);
}