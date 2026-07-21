package com.example.vendingMachine.demo.entities;

import com.example.vendingMachine.demo.enums.MachineState;
import com.example.vendingMachine.demo.state.VendingMachineState;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "vending_machine")
public class VendingMachine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String location;
    @Enumerated(EnumType.STRING)
    private MachineState machineState;
    @Transient
    private VendingMachineState currentState;
    private Boolean isOperational;

    @OneToMany(mappedBy = "vendingMachine")
    private List<Inventory> inventories;

    @OneToOne(mappedBy = "vendingMachine",cascade = CascadeType.ALL)
    private CashBox cashBox;

}
