package com.example.vendingMachine.demo.responseDTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ProductInventoryResponse {
   private Integer productId;
   private String productName;
   private Integer quantity;
   private Integer minThreshold;
}
