package com.example.vendingMachine.demo.entities;

import com.example.vendingMachine.demo.enums.TransactionStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="transaction")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "vending_machine_id")
    private VendingMachine vendingMachine;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private Double amountInserted;
    private Double amountRequired;
    private Double changeReturned;
    @Enumerated(EnumType.STRING)
    private TransactionStatus txnStatus;

    private LocalDateTime timestamp;

}
