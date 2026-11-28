package com.example.demo.client;


import org.springframework.stereotype.Component;

@Component
public class InventoryClientFallback implements InventoryClient {

    @Override
    public Object reduceStock(
            Long restaurantId,
            String foodName,
            int quantity) {

        throw new RuntimeException(
                "Inventory service is unavailable or stock could not be reduced"
        );
    }
}