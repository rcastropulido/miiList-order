package com.miiList.order.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.miiList.order.domain.model.Order;


public interface IOrderRepository {
	
	Order save(Order order);
	
	List<Order> findAll();
	
    Optional<Order> findById(Long id);
    
    void deleteById(Number id);
}