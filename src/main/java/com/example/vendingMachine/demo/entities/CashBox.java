package com.example.vendingMachine.demo.entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="cash_box")
public class CashBox {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name="vending_machine_id")
    private VendingMachine vendingMachine;

    private Double totalAmount;

    @OneToMany(mappedBy = "cashBox",cascade = CascadeType.ALL)
    private List<CashDenomination> cashDenominations;

}
