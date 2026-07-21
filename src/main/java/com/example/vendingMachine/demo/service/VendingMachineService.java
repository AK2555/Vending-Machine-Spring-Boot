package com.example.vendingMachine.demo.service;

import com.example.vendingMachine.demo.responseDTOs.InventoryStatusResponse;
import com.example.vendingMachine.demo.responseDTOs.ProductResponse;

import java.util.List;

public interface VendingMachineService {
    List<ProductResponse> getAvailableProducts(Integer vendingMachineId);
    ProductResponse getProductDetails(Integer vendingMachineId,Integer productId);
    InventoryStatusResponse getInventoryStatus(Integer vendingMachineId);
}
