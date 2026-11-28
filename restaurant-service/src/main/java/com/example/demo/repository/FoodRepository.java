package com.example.demo.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Food;

import java.util.List;
import java.util.Optional;

public interface FoodRepository extends JpaRepository<Food, Long> {

    List<Food> findByRestaurantId(Long restaurantId);

    Optional<Food> findByIdAndRestaurant_Id(
            Long foodId,
            Long restaurantId);

    Optional<Food> findByRestaurant_IdAndName(
            Long restaurantId,
            String name);
}