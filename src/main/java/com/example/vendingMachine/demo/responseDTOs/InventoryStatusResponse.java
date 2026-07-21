package com.example.vendingMachine.demo.responseDTOs;

import java.util.List;

public class InventoryStatusResponse {
    private Integer totalProducts;
    private Integer totalItems;
    private List<ProductInventoryResponse> products;
}
