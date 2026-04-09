package com.ordermanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ordermanagement.entity.OrderEntity;
import com.ordermanagement.entity.ProductEntity;
import com.ordermanagement.repository.OrderRepository;

@Service
public class OrderSerivceImpl implements OrderService{
	
	 @Autowired
	    private OrderRepository orderRepository;

	 @Override
	 public String placeOrder(OrderEntity order) {

		 if (order == null) {
	            throw new RuntimeException("Order cannot be null");
	        }

	        if (order.getProducts() == null || order.getProducts().isEmpty()) {
	            throw new RuntimeException("Order must contain at least one product");
	        }

	        double total = 0;

	        // 🔥 Loop through products
	        for (ProductEntity product : order.getProducts()) {

	            if (product == null) {
	                throw new RuntimeException("Product cannot be null");
	            }

	            if (product.getProductName() == null || product.getProductName().isEmpty()) {
	                throw new RuntimeException("Product name is required");
	            }

	            if (product.getPrice() == null || product.getPrice() <= 0) {
	                throw new RuntimeException("Invalid price for " + product.getProductName());
	            }

	            if (product.getQuantity() == null || product.getQuantity() <= 0) {
	                throw new RuntimeException("Invalid quantity for " + product.getProductName());
	            }

	            // 🔥 Business logic
	            total += product.getPrice() * product.getQuantity();
	        }

	        // 🔥 Set calculated values
	        order.setTotalAmount(total);
	        order.setStatus("CREATED");

	        // 🔥 Save to DB
	        orderRepository.save(order);

	        return "Order placed successfully";
	    }

	    @Override
	    public List<OrderEntity> getAllOrders() {
	        return orderRepository.findAll();
	    }

	    @Override
	    public void deleteOrder(Long id) {
	        if (!orderRepository.existsById(id)) {
	            throw new RuntimeException("Order not found with id: " + id);
	        }
	        orderRepository.deleteById(id);
	    }

	    @Override
	    public String updateStatus(Long id, String status) {

	        OrderEntity order = orderRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Order not found"));

	        if (status == null || status.isEmpty()) {
	            throw new RuntimeException("Status cannot be empty");
	        }

	        order.setStatus(status);
	        orderRepository.save(order);

	        return "Order status updated successfully";
	    }
}
