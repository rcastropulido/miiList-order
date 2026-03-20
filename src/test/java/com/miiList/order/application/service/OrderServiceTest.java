package com.miiList.order.application.service;

import com.miiList.common.domain.exception.NotFoundException;
import com.miiList.order.domain.model.Order;
import com.miiList.order.domain.model.OrderItem;
import com.miiList.order.domain.port.out.IOrderRepository;

import org.junit.jupiter.api.BeforeEach; 
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks; 
import org.mockito.Mock; 
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*; 
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

	@Mock private IOrderRepository orderRepository;
	@InjectMocks private OrderService orderService;
	
    private Order order;
    private List<OrderItem> orderItems;
    
	
	@BeforeEach
	void setUp() {
        OrderItem item1 = new OrderItem(1L, "Producto 1", 2, 25.50);
        OrderItem item2 = new OrderItem(2L, "Producto 2", 1, 99.00);
        orderItems = Arrays.asList(item1, item2);
		
	    order = new Order(1L, orderItems, 150.00);
	}
	
	
	@Test
	void testAddOrder_Success() {
	    when(orderRepository.save(order)).thenReturn(order);

	    Order result = orderService.addOrder(order);

	    assertEquals(order, result);
	    verify(orderRepository, times(1)).save(order);
	}

	@Test
	void testDeleteOrder_NotFound() {
	    when(orderRepository.findById(1L)).thenReturn(Optional.empty());

	    assertThrows(NotFoundException.class, () -> orderService.deleteOrder(1L));

	    verify(orderRepository, times(1)).findById(1L);
	    verify(orderRepository, never()).deleteById(anyLong());
	}

	@Test
	void orders_WithoutFilter_ReturnsAllOrders() {
	    when(orderRepository.findAll()).thenReturn(List.of(order));

	    List<Order> result = orderService.orders();

	    assertEquals(1, result.size());
	    verify(orderRepository).findAll();
	}

	@Test
	void addOrder_WithValidOrder_SavesAndReturnsOrder() {
	    when(orderRepository.save(order)).thenReturn(order);

	    Order result = orderService.addOrder(order);

	    assertNotNull(result);
	    verify(orderRepository).save(order);
	}

	@Test
	void testDeleteOrder_Success() {
	    when(orderRepository.findById(1L)).thenReturn(Optional.of(order));
	    doNothing().when(orderRepository).deleteById(1L);

	    assertDoesNotThrow(() -> orderService.deleteOrder(1L));

	    verify(orderRepository, times(1)).findById(1L);
	    verify(orderRepository, times(1)).deleteById(1L);
	}	
}