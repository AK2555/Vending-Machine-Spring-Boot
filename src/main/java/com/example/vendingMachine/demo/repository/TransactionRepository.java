package com.example.vendingMachine.demo.repository;

import com.example.vendingMachine.demo.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction,Integer> {
}
