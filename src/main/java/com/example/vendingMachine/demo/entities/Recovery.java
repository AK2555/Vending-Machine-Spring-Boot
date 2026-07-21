package com.example.vendingMachine.demo.entities;

import com.example.vendingMachine.demo.enums.MachineState;
import com.example.vendingMachine.demo.enums.RecoveryStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "recovery")
public class Recovery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "vending_machine_id")
    private VendingMachine vendingMachine;

    @OneToOne
    @JoinColumn(name="transaction_id")
    private Transaction transaction;

    @Enumerated(EnumType.STRING)
    private MachineState vendingMachineState;

    @Enumerated(EnumType.STRING)
    private RecoveryStatus recoveryStatus;

    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

}
