package com.example.demo.client;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(
        name = "INVENTORY-SERVICE",
        fallback = InventoryClientFallback.class
)
public interface InventoryClient {

    @PutMapping("/inventory/reduce")
    Object reduceStock(
            @RequestParam Long restaurantId,
            @RequestParam String foodName,
            @RequestParam int quantity
    );
}