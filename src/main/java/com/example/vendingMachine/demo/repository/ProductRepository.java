package com.example.vendingMachine.demo.repository;

import com.example.vendingMachine.demo.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}
