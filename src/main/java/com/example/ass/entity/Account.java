package com.example.ass.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Account")
public class Account {

    @Id
    String username;

    String password;

    String fullname;

    String email;

    String photo;

    Boolean activated;

    Boolean admin;

    public boolean isAdmin() {
        return admin;
    }

    public boolean isActivated() {
        return activated;
    }
}

