package com.example.ass.service;

import com.example.ass.entity.OrderDetail;

import java.util.List;

public interface OrderDetailService {
    List<OrderDetail> findAll();
    OrderDetail findById(Long id);
    OrderDetail save(OrderDetail detail);
}

