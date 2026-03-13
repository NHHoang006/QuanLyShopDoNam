package com.example.ass.dao;


import com.example.ass.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByCategoryId(String cid);

}

