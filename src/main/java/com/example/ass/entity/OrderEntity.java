package com.example.ass.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@Entity
@Table(name = "Orders")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(name = "Username")
    String username;

    @Temporal(TemporalType.TIMESTAMP)
    Date createDate = new Date();

    String address;
    @Column(name = "Fullname")
    private String fullname;

    @Column(name = "Phone")
    private String phone;

    @Column(name = "Note")
    private String note;

    @OneToMany(mappedBy = "order")
    List<OrderDetail> orderDetails;
}