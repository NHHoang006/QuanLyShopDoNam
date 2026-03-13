package com.example.ass.controller;

import com.example.ass.entity.Account;
import com.example.ass.entity.OrderEntity;
import com.example.ass.entity.OrderDetail;
import com.example.ass.service.AuthService;
import com.example.ass.service.CartService;
import com.example.ass.service.OrderDetailService;
import com.example.ass.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    AuthService auth;

    @Autowired
    CartService cart;

    @Autowired
    OrderService orderService;

    @Autowired
    OrderDetailService orderDetailService;

    // Mở form checkout
    @GetMapping("/checkout")
    public String checkout(Model model) {

        //
        model.addAttribute("cart", cart);

        //
        model.addAttribute("total", cart.getTotal());

        return "order/checkout";
    }

    //
    @PostMapping("/checkout")
    public String purchase(
            @RequestParam("fullname") String fullname,
            @RequestParam("phone") String phone,
            @RequestParam("address") String address,
            @RequestParam(value = "note", required = false) String note,
            Model model
    ) {
        Account user = auth.getUser();
        if (user == null) {
            return "redirect:/auth/login";
        }

        //
        OrderEntity order = new OrderEntity();
        order.setUsername(user.getUsername());
        order.setFullname(fullname);
        order.setPhone(phone);
        order.setAddress(address);
        order.setNote(note);
        order.setCreateDate(new Date());

        OrderEntity savedOrder = orderService.save(order);

        //
        cart.getItems().forEach(item -> {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(savedOrder);
            detail.setProduct(item.getProduct());
            detail.setPrice(item.getProduct().getPrice());
            detail.setQuantity(item.getQuantity());
            orderDetailService.save(detail);
        });

        //
        cart.clear();

        model.addAttribute("order", savedOrder);
        return "order/success";
    }

}