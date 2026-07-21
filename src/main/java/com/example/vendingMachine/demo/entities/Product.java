package com.example.vendingMachine.demo.entities;

import com.example.vendingMachine.demo.enums.ProductCategory;
import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private Double price;
    @Enumerated(EnumType.STRING)
    private ProductCategory category;
}
