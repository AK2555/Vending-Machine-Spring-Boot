package com.example.vendingMachine.demo.requestDTOs;

import com.example.vendingMachine.demo.enums.Denomination;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PaymentRequest {
    @NotNull(message = "Product Id is required")
    private Integer productId;
    @NotNull(message = "Payment denominations required")
    private Map<Denomination,Integer> denominations;
    @NotNull(message = "Total amount is required")
    @Positive(message = "Amount must be greater than Zero")
    private Double totalAmount;
}
