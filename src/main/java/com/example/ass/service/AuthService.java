package com.example.ass.service;

import com.example.ass.entity.Account;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    HttpSession session;

    // Lưu user vào session
    public void setUser(Account acc) {
        session.setAttribute("user", acc);
    }

    // Lấy user hiện tại
    public Account getUser() {
        return (Account) session.getAttribute("user");
    }

    // Kiểm tra đăng nhập
    public boolean isLoggedIn() {
        return getUser() != null;
    }

    // Kiểm tra quyền admin
    public boolean isAdmin() {
        Account acc = getUser();
        return acc != null && acc.isAdmin();
    }

    // Đăng xuất
    public void logout() {
        session.removeAttribute("user");
    }
}
