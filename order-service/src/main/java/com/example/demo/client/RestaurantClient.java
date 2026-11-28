package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "restaurant-service",
        fallback = RestaurantClientFallback.class
)
public interface RestaurantClient {

    @GetMapping("/restaurants/{restaurantId}")
    Object getRestaurantById(
            @PathVariable Long restaurantId);

    @GetMapping("/restaurants/{restaurantId}/foods/name/{foodName}")
    FoodResponse getFoodByName(
            @PathVariable Long restaurantId,
            @PathVariable String foodName);
}