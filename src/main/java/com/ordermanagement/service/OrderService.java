package com.ordermanagement.service;

import java.util.List;

import com.ordermanagement.entity.OrderEntity;

public interface OrderService {
	
	String placeOrder(OrderEntity order);

    List<OrderEntity> getAllOrders();
    
    void deleteOrder(Long id);   // ✅ add this

    String updateStatus(Long id, String status);  

}
