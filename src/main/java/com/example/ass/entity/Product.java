package com.example.ass.entity;


import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;

@Data
@Entity
@Table(name = "Product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private Double price;

    private Integer quantity;

    private String image;

    private Boolean available = true;  // FIX LỖI NULL

    @ManyToOne
    @JoinColumn(name = "CategoryId")
    private Category category;

    @Column(name = "CreateDate")
    private Date createDate = new Date(); // auto tạo
}
