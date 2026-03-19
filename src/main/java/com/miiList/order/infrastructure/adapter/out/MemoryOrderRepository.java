package com.miiList.order.infrastructure.adapter.out;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.miiList.order.data.MemoryDB;
import com.miiList.order.domain.model.Order;
import com.miiList.order.domain.port.out.IOrderRepository;


@Component
public class MemoryOrderRepository implements IOrderRepository {
	
	@Override
	public Order save(Order order) {
		Long orderID = MemoryDB.orderID++;
		Order newOrder = new Order(orderID, order.products(), order.total());
		
		MemoryDB.orders.put(orderID, newOrder);
		return newOrder;
	}
	
	@Override
	public List<Order> findAll() {
		return MemoryDB.orders.values().stream().toList();
	}
	
	@Override
	public Optional<Order> findById(Long id) {
	    return Optional.ofNullable(MemoryDB.orders.get(id));
	}

	@Override
	public void deleteById(Number id) {
		MemoryDB.orders.remove(id);
	}
}