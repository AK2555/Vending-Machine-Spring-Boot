package com.example.vendingMachine.demo.repository;

import com.example.vendingMachine.demo.entities.CashDenomination;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CashDenominationRepository extends JpaRepository<CashDenomination,Integer> {
}
