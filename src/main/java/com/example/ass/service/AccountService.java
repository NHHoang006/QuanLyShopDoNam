package com.example.ass.service;

import com.example.ass.entity.Account;

import java.util.List;

public interface AccountService {
    List<Account> findAll();
    Account findById(String username);
    Account save(Account account);
    void delete(String username);
}

