package com.example.ass.controller;

import com.example.ass.dao.CategoryRepository;
import com.example.ass.dao.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @Autowired
    ProductRepository productRepo;

    @Autowired
    CategoryRepository categoryRepo;

    // TRANG CHỦ
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("items", productRepo.findAll());
        model.addAttribute("categories", categoryRepo.findAll());
        return "home/index";
    }

    //
    @GetMapping("/product/list")
    public String list(Model model) {
        model.addAttribute("items", productRepo.findAll());
        model.addAttribute("categories", categoryRepo.findAll());
        return "product/list";
    }

    //
    @GetMapping("/product/category/{cid}")
    public String listByCategory(Model model, @PathVariable("cid") String cid) {
        model.addAttribute("items", productRepo.findByCategoryId(cid));
        model.addAttribute("categories", categoryRepo.findAll());
        return "product/list";
    }

    //
    @GetMapping("/product/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id) {
        model.addAttribute("item",
                productRepo.findById(id).orElse(null));
        model.addAttribute("categories", categoryRepo.findAll());
        return "product/detail";
    }

}
