package com.example.ass.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "OrderDetail")
public class OrderDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    int quantity;
    double price;

    @ManyToOne
    @JoinColumn(name = "OrderId")
    OrderEntity order;

    @ManyToOne
    @JoinColumn(name = "ProductId")
    Product product;
}