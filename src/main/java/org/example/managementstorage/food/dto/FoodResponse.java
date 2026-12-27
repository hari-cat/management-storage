package org.example.managementstorage.food.dto;

import org.example.managementstorage.food.Food;
import org.example.managementstorage.food.FoodCategory;

import java.time.LocalDateTime;

public record FoodResponse(
        Long id,
        String name,
        long quantity,
        FoodCategory category,
        LocalDateTime deletedAt,
        LocalDateTime createdAt,
        LocalDateTime expiredAt

) {
    public static FoodResponse from(Food food) {
        return new FoodResponse(food.getId(), food.getName(), food.getQuantity(), food.getCategory(), food.getDeletedAt(), food.getCreateAt(), food.getExpiredAt());
    }
}
