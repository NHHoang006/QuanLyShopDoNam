package com.example.ass.service.impl;

import com.example.ass.dao.ProductRepository;
import com.example.ass.model.CartItem;
import com.example.ass.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    ProductRepository productRepo;

    Map<Integer, CartItem> map = new HashMap<>();

    @Override
    public void add(Integer productId) {
        CartItem item = map.get(productId);
        if (item == null) {
            item = new CartItem(productRepo.findById(productId).get());
            map.put(productId, item);
        } else {
            item.setQuantity(item.getQuantity() + 1);
        }
    }

    @Override
    public void remove(Integer productId) {
        map.remove(productId);
    }

    @Override
    public void clear() {
        map.clear();
    }

    @Override
    public void update(Integer productId, int qty) {
        CartItem item = map.get(productId);
        if (item != null) {
            item.setQuantity(qty);
        }
    }

    @Override
    public Collection<CartItem> getItems() {
        return map.values();
    }

    @Override
    public int getCount() {
        return map.values().stream().mapToInt(i -> i.getQuantity()).sum();
    }

    @Override
    public double getTotal() {
        return map.values().stream().mapToDouble(i -> i.getAmount()).sum();
    }
}

