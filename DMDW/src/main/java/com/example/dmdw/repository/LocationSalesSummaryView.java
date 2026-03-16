package com.example.dmdw.repository;

public interface LocationSalesSummaryView {
    Long getLocationId();

    String getLocationName();

    Long getTotalTransactions();

    Long getTotalUnits();
}
