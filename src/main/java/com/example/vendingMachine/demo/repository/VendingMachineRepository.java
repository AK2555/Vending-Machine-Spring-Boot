package com.example.vendingMachine.demo.repository;

import com.example.vendingMachine.demo.entities.VendingMachine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendingMachineRepository extends JpaRepository<VendingMachine,Integer> {
}
