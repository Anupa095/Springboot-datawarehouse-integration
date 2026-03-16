package com.example.dmdw.service;

import com.example.dmdw.dto.LocationSalesSummaryResponse;
import com.example.dmdw.dto.MaxDailySalesResponse;
import com.example.dmdw.repository.FactSalesRepository;
import com.example.dmdw.repository.LocationSalesSummaryView;
import com.example.dmdw.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SalesReportService {

    private final SaleRepository saleRepository;
    private final FactSalesRepository factSalesRepository;

    public SalesReportService(SaleRepository saleRepository, FactSalesRepository factSalesRepository) {
        this.saleRepository = saleRepository;
        this.factSalesRepository = factSalesRepository;
    }

    public List<LocationSalesSummaryResponse> getSalesByProductAndLocation(
            Long productId,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    ) {
        List<LocationSalesSummaryView> rows = saleRepository.findSalesByProductAndLocationForPeriod(
                productId,
                startDateTime,
                endDateTime
        );

        return rows.stream()
                .map(row -> new LocationSalesSummaryResponse(
                        row.getLocationId(),
                        row.getLocationName(),
                        row.getTotalTransactions(),
                        row.getTotalUnits()
                ))
                .toList();
    }

    public MaxDailySalesResponse getMaxDailyUnitsForProductAtLocation(
            Long productId,
            Long locationId,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    ) {
        Integer maxUnits = saleRepository.findMaxDailyUnitsByProductAndLocationForPeriod(
                productId,
                locationId,
                startDateTime,
                endDateTime
        );

        return new MaxDailySalesResponse(productId, locationId, maxUnits == null ? 0 : maxUnits);
    }

    // --- Phase 2: DW Queries ---

    public List<LocationSalesSummaryResponse> getSalesByProductAndLocationDw(
            Long productId,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    ) {
        // Convert LocalDateTime to date_id (YYYYMMDD)
        Integer startDateId = toDateId(startDateTime);
        Integer endDateId = toDateId(endDateTime);

        List<LocationSalesSummaryView> rows = factSalesRepository.findSalesByProductAndLocationForPeriodDw(
                productId.intValue(),
                startDateId,
                endDateId
        );

        return rows.stream()
                .map(row -> new LocationSalesSummaryResponse(
                        row.getLocationId(),
                        row.getLocationName(),
                        row.getTotalTransactions(),
                        row.getTotalUnits()
                ))
                .toList();
    }

    public MaxDailySalesResponse getMaxDailyUnitsForProductAtLocationDw(
            Long productId,
            Long locationId,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    ) {
        Integer startDateId = toDateId(startDateTime);
        Integer endDateId = toDateId(endDateTime);

        Integer maxUnits = factSalesRepository.findMaxDailyUnitsByProductAndLocationForPeriodDw(
                productId.intValue(),
                locationId.intValue(),
                startDateId,
                endDateId
        );

        return new MaxDailySalesResponse(productId, locationId, maxUnits == null ? 0 : maxUnits);
    }

    private Integer toDateId(LocalDateTime dateTime) {
        return dateTime.getYear() * 10000 + dateTime.getMonthValue() * 100 + dateTime.getDayOfMonth();
    }
}
