package com.example.demo.controller;


import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Food;
import com.example.demo.service.FoodService;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @PostMapping("/{restaurantId}/foods")
    public Food addFood(
            @PathVariable Long restaurantId,
            @RequestBody Food food) {

        return foodService.addFood(restaurantId, food);
    }

    @GetMapping("/{restaurantId}/foods")
    public List<Food> getFoods(
            @PathVariable Long restaurantId) {

        return foodService.getFoodsByRestaurant(restaurantId);
    }

    @GetMapping("/foods/{id}")
    public Food getFood(@PathVariable Long id) {

        return foodService.getFoodById(id);
    }

    @PutMapping("/foods/{id}")
    public Food updateFood(
            @PathVariable Long id,
            @RequestBody Food food) {

        return foodService.updateFood(id, food);
    }

    @DeleteMapping("/foods/{id}")
    public String deleteFood(@PathVariable Long id) {

        foodService.deleteFood(id);

        return "Food deleted successfully";
    }
    
    @GetMapping("/{restaurantId}/foods/{foodId}")
    public Food getFoodByRestaurant(
            @PathVariable Long restaurantId,
            @PathVariable Long foodId) {

        return foodService.getFoodByRestaurant(restaurantId, foodId);
    }
    
    @GetMapping("/{restaurantId}/foods/name/{foodName}")
    public Food getFoodByName(
            @PathVariable Long restaurantId,
            @PathVariable String foodName) {

        return foodService.getFoodByName(
                restaurantId,
                foodName);
    }
}