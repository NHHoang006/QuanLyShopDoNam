package com.example.ass.controller;

import com.example.ass.dao.AccountRepository;
import com.example.ass.entity.Account;
import com.example.ass.service.AuthService;
import com.example.ass.service.CookieService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AccountRepository accountRepo;

    @Autowired
    AuthService authService;

    @Autowired
    CookieService cookieService;

    @GetMapping("/login")
    public String loginForm(Model model, HttpServletRequest request) {

        String username = cookieService.get("username", request);
        String password = cookieService.get("password", request);

        model.addAttribute("username", username);
        model.addAttribute("password", password);

        return "auth/login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(required = false) boolean remember,
            Model model,
            HttpServletResponse response) {

        Account acc = accountRepo.findById(username).orElse(null);

        if (acc == null || !acc.getPassword().equals(password)) {
            model.addAttribute("message", "Sai tài khoản hoặc mật khẩu!");
            return "auth/login";
        }

        //  session
        authService.setUser(acc);

        //  cookie
        if (remember) {
            cookieService.set("username", username, 24, response);
            cookieService.set("password", password, 24, response);
        } else {
            cookieService.remove("username", response);
            cookieService.remove("password", response);
        }

        return "redirect:/";
    }

    @GetMapping("/logout")
    public String logout() {
        authService.logout();
        return "redirect:/auth/login";
    }
}
