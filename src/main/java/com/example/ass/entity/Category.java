package com.example.ass.entity;



import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Category")
public class Category {

    @Id
    private String id;

    private String name;
}

