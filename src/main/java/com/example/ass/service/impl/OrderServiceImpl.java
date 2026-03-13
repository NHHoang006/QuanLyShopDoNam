package com.example.ass.service.impl;

import com.example.ass.dao.OrderRepository;
import com.example.ass.entity.OrderDetail;
import com.example.ass.entity.OrderEntity;
import com.example.ass.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    OrderRepository repo;

    @Override
    public List<OrderEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public OrderEntity findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public OrderEntity save(OrderEntity order) {
        return repo.save(order);
    }
}
