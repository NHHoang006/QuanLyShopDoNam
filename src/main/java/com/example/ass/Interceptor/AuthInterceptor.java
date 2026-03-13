package com.example.ass.Interceptor;

import com.example.ass.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    AuthService authService;

    @Override
    public boolean preHandle(HttpServletRequest req,
                             HttpServletResponse res,
                             Object handler) throws Exception {

        String uri = req.getRequestURI();

        boolean adminPage = uri.startsWith("/admin");
        boolean orderPage = uri.startsWith("/order");
        boolean accountSecurePage = uri.contains("/account/change-password")
                || uri.contains("/account/edit-profile");

        if (adminPage) {
            if (!authService.isAdmin()) {
                res.sendRedirect("/auth/login");
                return false;
            }
        }

        if (orderPage || accountSecurePage) {
            if (!authService.isLoggedIn()) {
                res.sendRedirect("/auth/login");
                return false;
            }
        }

        return true;
    }
}
