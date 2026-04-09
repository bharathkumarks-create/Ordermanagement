package com.ordermanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ordermanagement.entity.OrderEntity;
import com.ordermanagement.service.OrderService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/orders")
public class OrderController {
	
	@Autowired
	private OrderService orderService;
	
	@PostMapping("/place")
	public String placeOrder(@RequestBody OrderEntity Order) {
		return orderService.placeOrder(Order);
	}
	
	@GetMapping("/all")
    public List<OrderEntity> getAllOrders() {
        return orderService.getAllOrders();
    }
	
	
	@DeleteMapping("/delete/{id}")
	public String deletOrder(@PathVariable Long id) {
		orderService.deleteOrder(id);
		return "order deleted successfully";
	}
	
	@PutMapping("/status/{id}")
	public String updateStatus(@PathVariable Long id,
			                   @RequestParam String status) {
		return orderService.updateStatus(id, status);
	}
	
	

}
