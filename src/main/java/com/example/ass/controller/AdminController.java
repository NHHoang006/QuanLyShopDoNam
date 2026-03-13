package com.example.ass.controller;

import com.example.ass.entity.Category;
import com.example.ass.entity.OrderEntity;
import com.example.ass.entity.Product;
import com.example.ass.service.CategoryService;
import com.example.ass.service.OrderService;
import com.example.ass.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    ProductService productService;

    @Autowired
    CategoryService categoryService;
    @Autowired
    private OrderService orderService;

    // TRANG CHỦ ADMIN
    @GetMapping
    public String home(Model model) {
        model.addAttribute("title", "Trang quản trị");
        model.addAttribute("view", "admin/home");
        return "admin/layout";
    }

    // ============================
    //         PRODUCT
    // ============================

    @GetMapping("/products")
    public String productList(Model model) {
        model.addAttribute("title", "Quản lý sản phẩm");
        model.addAttribute("view", "admin/product-list");
        model.addAttribute("active", "products");
        model.addAttribute("list", productService.findAll());
        return "admin/layout";
    }

    @GetMapping("/products/add")
    public String addProduct(Model model) {
        model.addAttribute("title", "Thêm sản phẩm");
        model.addAttribute("view", "admin/product-form");
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.findAll());
        return "admin/layout";
    }

    @GetMapping("/products/edit/{id}")
    public String editProduct(@PathVariable Integer id, Model model) {
        model.addAttribute("title", "Sửa sản phẩm");
        model.addAttribute("view", "admin/product-form");
        model.addAttribute("product", productService.findById(id));
        model.addAttribute("categories", categoryService.findAll());
        return "admin/layout";
    }

    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute Product p) {

        // nếu category.id bị null -> giữ nguyên product cũ
        if (p.getCategory() != null && p.getCategory().getId() != null) {
            Category cate = categoryService.findById(p.getCategory().getId());
            p.setCategory(cate);
        }

        // đảm bảo available không null
        if (p.getAvailable() == null) {
            p.setAvailable(true);
        }

        productService.save(p);
        return "redirect:/admin/products";
    }

    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Integer id) {
        productService.delete(id);
        return "redirect:/admin/products";
    }

    // ============================
    //         CATEGORY
    // ============================

    @GetMapping("/categories")
    public String categories(Model model) {
        model.addAttribute("title", "Quản lý loại hàng");
        model.addAttribute("view", "admin/category-list");
        model.addAttribute("list", categoryService.findAll());
        return "admin/layout";
    }

    @GetMapping("/categories/add")
    public String addCategory(Model model) {
        model.addAttribute("title", "Thêm danh mục");
        model.addAttribute("view", "admin/category-form");
        model.addAttribute("category", new Category());
        return "admin/layout";
    }

    @GetMapping("/categories/edit/{id}")
    public String editCategory(@PathVariable String id, Model model) {
        model.addAttribute("title", "Sửa danh mục");
        model.addAttribute("view", "admin/category-form");
        model.addAttribute("category", categoryService.findById(id));
        return "admin/layout";
    }

    @PostMapping("/categories/save")
    public String saveCategory(@ModelAttribute Category c) {

        // nếu thêm mới thì tự sinh ID
        if (c.getId() == null || c.getId().trim().isEmpty()) {
            c.setId(generateCategoryId());
        }

        categoryService.save(c);
        return "redirect:/admin/categories";
    }

    // HÀM TẠO ID: CAT001, CAT002, ...
    private String generateCategoryId() {
        long count = categoryService.findAll().size() + 1;
        return String.format("C%03d", count);
    }

    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable String id) {
        categoryService.delete(id);
        return "redirect:/admin/categories";
    }

    //Xem hóa đơn
    @GetMapping("/orders")
    public String orderList(Model model) {
        List<OrderEntity> list = orderService.findAll();

        Map<Long, Double> totals = new HashMap<>();

        for (OrderEntity o : list) {
            double sum = o.getOrderDetails()
                    .stream()
                    .mapToDouble(od -> od.getPrice() * od.getQuantity())
                    .sum();
            totals.put(o.getId(), sum);
        }

        model.addAttribute("list", list);
        model.addAttribute("totals", totals);
        model.addAttribute("title", "Danh sách hóa đơn");
        model.addAttribute("view", "admin/order-list");
        return "admin/layout";
    }
}