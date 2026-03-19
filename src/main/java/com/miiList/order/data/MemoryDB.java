package com.miiList.order.data;

import java.util.HashMap;
import java.util.Map;

import com.miiList.order.domain.model.Order;


public class MemoryDB {
	
	public static Long orderID = 1L;	
	public static Map<Long, Order> orders = new HashMap<Long, Order>();
	
}