package com.example.vendingMachine.demo.responseDTOs;

import com.example.vendingMachine.demo.enums.ProductCategory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductResponse {
    private Integer id;
    private String name;
    private Double price;
    private Integer quantity;
    private ProductCategory productCategory;
}
