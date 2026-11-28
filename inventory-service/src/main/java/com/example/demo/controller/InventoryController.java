package com.example.demo.controller;


import com.example.demo.entity.Inventory;
import com.example.demo.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping
    public Inventory addInventory(@RequestBody Inventory inventory) {
        return inventoryService.addInventory(inventory);
    }

    @GetMapping
    public List<Inventory> getAllInventory() {
        return inventoryService.getAllInventory();
    }

    @GetMapping("/{restaurantId}/{foodName}")
    public Inventory getInventory(
            @PathVariable Long restaurantId,
            @PathVariable String foodName) {

        return inventoryService.getInventory(
                restaurantId,
                foodName
        );
    }
    
    @PutMapping("/reduce")
    public Inventory reduceStock(
            @RequestParam Long restaurantId,
            @RequestParam String foodName,
            @RequestParam int quantity) {

        return inventoryService.reduceStock(
                restaurantId,
                foodName,
                quantity
        );
    }
    
    
    @PutMapping("/add")
    public Inventory addStock(
            @RequestParam Long restaurantId,
            @RequestParam String foodName,
            @RequestParam int quantity) {

        return inventoryService.addStock(
                restaurantId,
                foodName,
                quantity
        );
    }
    
}
