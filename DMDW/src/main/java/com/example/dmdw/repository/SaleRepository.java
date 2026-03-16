package com.example.dmdw.repository;

import com.example.dmdw.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    @Query(value = """
            SELECT
                s.location_id AS locationId,
                l.location_name AS locationName,
                COUNT(*) AS totalTransactions,
                COALESCE(SUM(s.quantity), 0) AS totalUnits
            FROM sales s
            JOIN location l ON l.id = s.location_id
            WHERE s.product_id = :productId
              AND s.sale_datetime >= :startDateTime
              AND s.sale_datetime < :endDateTime
            GROUP BY s.location_id, l.location_name
            ORDER BY l.location_name
            """, nativeQuery = true)
    List<LocationSalesSummaryView> findSalesByProductAndLocationForPeriod(
            @Param("productId") Long productId,
            @Param("startDateTime") LocalDateTime startDateTime,
            @Param("endDateTime") LocalDateTime endDateTime
    );

    @Query(value = """
            SELECT COALESCE(MAX(daily_units), 0)
            FROM (
                SELECT CAST(s.sale_datetime AS DATE) AS sales_day,
                       SUM(s.quantity) AS daily_units
                FROM sales s
                WHERE s.product_id = :productId
                  AND s.location_id = :locationId
                  AND s.sale_datetime >= :startDateTime
                  AND s.sale_datetime < :endDateTime
                GROUP BY CAST(s.sale_datetime AS DATE)
            ) t
            """, nativeQuery = true)
    Integer findMaxDailyUnitsByProductAndLocationForPeriod(
            @Param("productId") Long productId,
            @Param("locationId") Long locationId,
            @Param("startDateTime") LocalDateTime startDateTime,
            @Param("endDateTime") LocalDateTime endDateTime
    );
}
