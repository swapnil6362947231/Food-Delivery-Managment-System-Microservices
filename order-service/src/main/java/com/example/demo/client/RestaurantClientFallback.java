package com.example.demo.client;

import org.springframework.stereotype.Component;

@Component
public class RestaurantClientFallback implements RestaurantClient {

    @Override
    public Object getRestaurantById(Long restaurantId) {

        return "Restaurant Service is currently unavailable. Please try again later.";
    }

    @Override
    public FoodResponse getFoodByName(
            Long restaurantId,
            String foodName) {

        FoodResponse response = new FoodResponse();

        response.setAvailable(false);
        response.setPrice(0);

        return response;
    }
}