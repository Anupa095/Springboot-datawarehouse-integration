package com.example.dmdw.dto;

public record LocationSalesSummaryResponse(
        Long locationId,
        String locationName,
        Long totalTransactions,
        Long totalUnits
) {
}
