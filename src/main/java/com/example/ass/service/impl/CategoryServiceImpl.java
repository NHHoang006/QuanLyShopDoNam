package com.example.ass.service.impl;
import com.example.ass.dao.CategoryRepository;
import com.example.ass.entity.Category;
import com.example.ass.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    CategoryRepository repo;

    @Override
    public List<Category> findAll() {
        return repo.findAll();
    }

    @Override
    public Category findById(String id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Category save(Category cate) {
        return repo.save(cate);
    }

    @Override
    public void delete(String id) {
        repo.deleteById(id);
    }
}

