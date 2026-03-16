package com.example.dmdw.controller;

import com.example.dmdw.dto.LocationSalesSummaryResponse;
import com.example.dmdw.dto.MaxDailySalesResponse;
import com.example.dmdw.service.SalesReportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class SalesReportController {

    private final SalesReportService salesReportService;

    public SalesReportController(SalesReportService salesReportService) {
        this.salesReportService = salesReportService;
    }

    @GetMapping("/product/{productId}/sales-by-location")
    public List<LocationSalesSummaryResponse> getSalesByProductAndLocation(
            @PathVariable Long productId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end
    ) {
        return salesReportService.getSalesByProductAndLocation(productId, start, end);
    }

    @GetMapping("/product/{productId}/location/{locationId}/max-daily-sales")
    public MaxDailySalesResponse getMaxDailySales(
            @PathVariable Long productId,
            @PathVariable Long locationId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end
    ) {
        return salesReportService.getMaxDailyUnitsForProductAtLocation(productId, locationId, start, end);
    }

    // --- Phase 2: DW Endpoints ---

    @GetMapping("/dw/product/{productId}/sales-by-location")
    public List<LocationSalesSummaryResponse> getSalesByProductAndLocationDw(
            @PathVariable Long productId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end
    ) {
        return salesReportService.getSalesByProductAndLocationDw(productId, start, end);
    }

    @GetMapping("/dw/product/{productId}/location/{locationId}/max-daily-sales")
    public MaxDailySalesResponse getMaxDailySalesDw(
            @PathVariable Long productId,
            @PathVariable Long locationId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end
    ) {
        return salesReportService.getMaxDailyUnitsForProductAtLocationDw(productId, locationId, start, end);
    }
}
