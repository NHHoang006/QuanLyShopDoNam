package com.example.ass.service.impl;

import com.example.ass.dao.OrderDetailRepository;
import com.example.ass.entity.OrderDetail;
import com.example.ass.service.OrderDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderDetailServiceImpl implements OrderDetailService {

    @Autowired
    OrderDetailRepository repo;

    @Override
    public List<OrderDetail> findAll() {
        return repo.findAll();
    }

    @Override
    public OrderDetail findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public OrderDetail save(OrderDetail detail) {
        return repo.save(detail);
    }

}

