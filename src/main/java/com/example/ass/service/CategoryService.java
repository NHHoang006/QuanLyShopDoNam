package com.example.ass.service;

import com.example.ass.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> findAll();
    Category findById(String id);
    Category save(Category cate);
    void delete(String id);
}

