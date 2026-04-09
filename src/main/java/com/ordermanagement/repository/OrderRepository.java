package com.ordermanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ordermanagement.entity.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long>{

}
