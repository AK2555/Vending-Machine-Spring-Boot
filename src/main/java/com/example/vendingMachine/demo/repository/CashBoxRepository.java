package com.example.vendingMachine.demo.repository;

import com.example.vendingMachine.demo.entities.CashBox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CashBoxRepository extends JpaRepository<CashBox,Integer> {
}
