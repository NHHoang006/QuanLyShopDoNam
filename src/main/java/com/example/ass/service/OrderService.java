package com.example.ass.service;

import com.example.ass.entity.OrderEntity;

import java.util.List;

public interface OrderService {
    List<OrderEntity> findAll();
    OrderEntity findById(Long id);
    OrderEntity save(OrderEntity order);

}

