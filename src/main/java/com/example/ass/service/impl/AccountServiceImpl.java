package com.example.ass.service.impl;



import com.example.ass.dao.AccountRepository;
import com.example.ass.entity.Account;
import com.example.ass.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    AccountRepository repo;

    @Override
    public List<Account> findAll() {
        return repo.findAll();
    }

    @Override
    public Account findById(String username) {
        return repo.findById(username).orElse(null);
    }

    @Override
    public Account save(Account account) {
        return repo.save(account);
    }

    @Override
    public void delete(String username) {
        repo.deleteById(username);
    }
}

