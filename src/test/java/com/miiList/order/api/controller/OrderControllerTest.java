package com.miiList.order.api.controller;

import com.miiList.common.domain.exception.NotFoundException;
import com.miiList.order.api.dto.OrderMapper;
import com.miiList.order.api.dto.OrderRequest;
import com.miiList.order.api.dto.OrderResponse;
import com.miiList.order.domain.model.Order;
import com.miiList.order.domain.model.OrderItem;
import com.miiList.order.domain.port.in.IOrderService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @Mock
    private IOrderService orderService;

    @Mock
    private OrderMapper orderMapper;

    @InjectMocks
    private OrderController orderController;

    private Order order;
    private OrderRequest orderRequest;
    private OrderResponse orderResponse;
    private List<OrderItem> orderItems;

    
    @BeforeEach
    void setUp() {
        OrderItem item1 = new OrderItem(1L, "Producto 1", 2, 25.50);
        OrderItem item2 = new OrderItem(2L, "Producto 2", 1, 99.00);
        orderItems = Arrays.asList(item1, item2);
        
        order = new Order(1L, orderItems, 150.00);
        orderRequest = new OrderRequest(orderItems, 150.00);
        orderResponse = new OrderResponse(1L, orderItems, 150.00);
    }
    

    // --- GET /api/products ---
    
    @Test
    void orders_ReturnsAllOrders() {
        List<Order> orderList = List.of(order);
        List<OrderResponse> responseList = List.of(orderResponse);

        when(orderService.orders()).thenReturn(orderList);
        when(orderMapper.toResponseList(orderList)).thenReturn(responseList);

        List<OrderResponse> result = orderController.orders();

        assertEquals(1, result.size());
        verify(orderService).orders();
        verify(orderMapper).toResponseList(orderList);
    }

    @Test
    void orders_ReturnsEmptyList() {
        when(orderService.orders()).thenReturn(List.of());
        when(orderMapper.toResponseList(List.of())).thenReturn(List.of());

        List<OrderResponse> result = orderController.orders();

        assertTrue(result.isEmpty());
        verify(orderService).orders();
    }

    
    // --- POST /api/orders ---

    @Test
    void addOrder_ValidRequest_ReturnsOkWithOrderResponse() {
        when(orderMapper.toDomain(orderRequest)).thenReturn(order);
        when(orderService.addOrder(order)).thenReturn(order);
        when(orderMapper.toResponse(order)).thenReturn(orderResponse);

        ResponseEntity<OrderResponse> response = orderController.addOrder(orderRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(orderResponse, response.getBody());
        verify(orderMapper).toDomain(orderRequest);
        verify(orderService).addOrder(order);
        verify(orderMapper).toResponse(order);
    }

    
    // --- DELETE /api/orders/{id} ---

    @Test
    void deleteOrder_ExistingId_ReturnsNoContent() {
        doNothing().when(orderService).deleteOrder(1L);

        ResponseEntity<Void> response = orderController.deleteOrder(1L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
        verify(orderService).deleteOrder(1L);
    }

    @Test
    void deleteOrder_WhenServiceThrows_ExceptionPropagates() {
        doThrow(new NotFoundException("Order not found")).when(orderService).deleteOrder(99L);

        NotFoundException exception = assertThrows(NotFoundException.class, () -> orderController.deleteOrder(99L));

        assertEquals("Order not found", exception.getMessage());
    }
}