package com.example.vendingMachine.demo.state;

import com.example.vendingMachine.demo.entities.Transaction;
import com.example.vendingMachine.demo.entities.VendingMachine;

public interface VendingMachineState {
    Transaction processPayment(VendingMachine vendingMachine,PaymentRequest paymentRequest);
    void cancelPayment(VendingMachine vendingMachine,Integer txnId);
    String getStateName();
}
