package com.example.vendingMachine.demo.state;

import com.example.vendingMachine.demo.entities.Transaction;
import com.example.vendingMachine.demo.entities.VendingMachine;
import com.example.vendingMachine.demo.service.VendingMachineService;

public class IdleState implements VendingMachineState {
    @Override
    public Transaction processPayment(VendingMachine vendingMachine, PaymentRequest paymentRequest) {
        return null;
    }

    @Override
    public void cancelPayment(VendingMachine vendingMachine, Integer txnId) {

    }

    @Override
    public String getStateName() {
        return "";
    }
}
