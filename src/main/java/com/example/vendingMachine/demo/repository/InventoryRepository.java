package com.example.vendingMachine.demo.repository;

import com.example.vendingMachine.demo.entities.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory,Integer> {
}
