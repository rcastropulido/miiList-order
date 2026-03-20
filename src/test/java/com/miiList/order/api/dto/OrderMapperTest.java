package com.miiList.order.api.dto;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import com.miiList.order.domain.model.Order;
import com.miiList.order.domain.model.OrderItem;


@ExtendWith(MockitoExtension.class)
class OrderMapperTest {

    private OrderMapper mapper;
    
    private Order order;
    private OrderRequest orderRequest;
    private List<OrderItem> orderItems;
    

    @BeforeEach
    void setUp() {
    	mapper = new OrderMapper();
    	
        OrderItem item1 = new OrderItem(1L, "Producto 1", 2, 25.50);
        OrderItem item2 = new OrderItem(2L, "Producto 2", 1, 99.00);
        orderItems = Arrays.asList(item1, item2);
        
        order = new Order(1L, orderItems, 150.00);
        orderRequest = new OrderRequest(orderItems, 150.00);
    }

    @Test
    void toDomain_WithValidRequest_ReturnsOrder() {
        Order result = mapper.toDomain(orderRequest);

        assertNotNull(result);
        assertNull(result.id());
        assertEquals(orderItems, result.items());
        assertEquals(150.00, result.total());
    }

    @Test
    void toResponse_WithValidOrder_ReturnsOrderResponse() {
        OrderResponse result = mapper.toResponse(order);

        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals(orderItems, result.items());
        assertEquals(150.00, result.total());
    }

    @Test
    void toResponseList_WithMultipleOrders_ReturnsResponseList() {
        List<Order> orders = List.of(
            new Order(1L, orderItems, 150.00),
            new Order(2L, orderItems, 15.00)
        );

        List<OrderResponse> result = mapper.toResponseList(orders);

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).id());
        assertEquals(orderItems, result.get(0).items());
        assertEquals(2L, result.get(1).id());
        assertEquals(orderItems, result.get(1).items());
    }

    @Test
    void toResponseList_WithEmptyList_ReturnsEmptyList() {
        List<Order> orders = List.of();

        List<OrderResponse> result = mapper.toResponseList(orders);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}