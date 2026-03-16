package com.example.dmdw.dto;

public record MaxDailySalesResponse(
        Long productId,
        Long locationId,
        Integer maxDailyUnits
) {
}
