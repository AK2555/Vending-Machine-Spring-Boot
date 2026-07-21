package com.example.vendingMachine.demo.entities;

import com.example.vendingMachine.demo.enums.Denomination;
import jakarta.persistence.*;

@Entity
@Table(name = "cash_denomination")
public class CashDenomination {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name="cash_box_id")
    private CashBox cashBox;

    @Enumerated(EnumType.STRING)
    private Denomination denomination;

    private Integer count;
}
