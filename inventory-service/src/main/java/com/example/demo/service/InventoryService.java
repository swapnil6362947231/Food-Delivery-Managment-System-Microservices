package com.example.demo.service;


import com.example.demo.entity.Inventory;
import com.example.demo.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public Inventory addInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Inventory getInventory(
            Long restaurantId,
            String foodName) {

        return inventoryRepository
                .findByRestaurantIdAndFoodName(
                        restaurantId,
                        foodName
                )
                .orElseThrow(() ->
                        new RuntimeException("Inventory not found"));
    }
    
    public Inventory reduceStock(
            Long restaurantId,
            String foodName,
            int quantity) {

        Inventory inventory =
                inventoryRepository
                        .findByRestaurantIdAndFoodName(
                                restaurantId,
                                foodName
                        )
                        .orElseThrow(() ->
                                new RuntimeException("Inventory not found"));

        if (inventory.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        inventory.setQuantity(
                inventory.getQuantity() - quantity
        );

        if (inventory.getQuantity() == 0) {
            inventory.setAvailable(false);
        }

        return inventoryRepository.save(inventory);
    }
    
    
    public Inventory addStock(
            Long restaurantId,
            String foodName,
            int quantity) {

        Inventory inventory = inventoryRepository
                .findByRestaurantIdAndFoodName(
                        restaurantId,
                        foodName
                )
                .orElseThrow(() ->
                        new RuntimeException("Inventory not found"));

        inventory.setQuantity(
                inventory.getQuantity() + quantity
        );

        inventory.setAvailable(
                inventory.getQuantity() > 0
        );

        return inventoryRepository.save(inventory);
    }
}