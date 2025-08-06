package com.sha.spring_boot_device_seller.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name="purchases")//will have a databse table relation
public class Purchase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id",nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",referencedColumnName = "id",insertable = false, updatable = false)
    private User user;

    @Column(name = "product_id",nullable = false)
    private Long productId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="product_id",referencedColumnName = "id",insertable = false, updatable = false)
    private Product product;

    @Column(name = "price",nullable = false)
    private Long price;

    @Column(name = "color",nullable = false)
    private String color;

    @Column(name = "purchase_time",nullable = false)
    private LocalDateTime purchaseTime;

}

