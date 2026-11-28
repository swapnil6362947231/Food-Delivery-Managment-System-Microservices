package com.example.demo.service;



import org.springframework.stereotype.Service;

import com.example.demo.entity.Food;
import com.example.demo.entity.Restaurant;
import com.example.demo.repository.FoodRepository;
import com.example.demo.repository.RestaurantRepository;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;
    private final RestaurantRepository restaurantRepository;

    public FoodService(
            FoodRepository foodRepository,
            RestaurantRepository restaurantRepository) {

        this.foodRepository = foodRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public Food addFood(Long restaurantId, Food food) {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() ->
                        new RuntimeException("Restaurant not found"));

        food.setRestaurant(restaurant);

        return foodRepository.save(food);
    }

    public List<Food> getFoodsByRestaurant(Long restaurantId) {

        return foodRepository.findByRestaurantId(restaurantId);
    }

    public Food getFoodById(Long id) {

        return foodRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Food not found"));
    }

    public Food updateFood(Long id, Food food) {

        Food existing = getFoodById(id);

        existing.setName(food.getName());
        existing.setDescription(food.getDescription());
        existing.setPrice(food.getPrice());
        existing.setAvailable(food.isAvailable());

        return foodRepository.save(existing);
    }

    public void deleteFood(Long id) {

        Food food = getFoodById(id);

        foodRepository.delete(food);
    }

    public Food getFoodByRestaurant(
            Long restaurantId,
            Long foodId) {

        return foodRepository
                .findByIdAndRestaurant_Id(foodId, restaurantId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Food not found in this restaurant"));
    }

    public Food getFoodByName(
            Long restaurantId,
            String foodName) {

        return foodRepository
                .findByRestaurant_IdAndName(
                        restaurantId,
                        foodName)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Food not found in this restaurant"));
    }
}