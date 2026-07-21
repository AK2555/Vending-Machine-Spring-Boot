package com.example.vendingMachine.demo.service;

import com.example.vendingMachine.demo.responseDTOs.InventoryStatusResponse;
import com.example.vendingMachine.demo.responseDTOs.ProductResponse;

import java.util.List;

public class VendingMachineServiceImpl implements VendingMachineService{
    @Override
    public List<ProductResponse> getAvailableProducts(Integer vendingMachineId) {
        return List.of();
    }

    @Override
    public ProductResponse getProductDetails(Integer vendingMachineId, Integer productId) {
        return null;
    }

    @Override
    public InventoryStatusResponse getInventoryStatus(Integer vendingMachineId) {
        return null;
    }
}
