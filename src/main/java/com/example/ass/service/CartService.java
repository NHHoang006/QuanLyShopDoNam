package com.example.ass.service;


import com.example.ass.model.CartItem;

import java.util.Collection;

public interface CartService {

    void add(Integer productId);
    void remove(Integer productId);
    void clear();
    void update(Integer productId, int qty);
    int getCount();
    double getTotal();

    Collection<CartItem> getItems();
}


