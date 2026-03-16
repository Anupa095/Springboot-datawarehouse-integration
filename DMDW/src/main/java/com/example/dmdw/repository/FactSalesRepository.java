package com.example.dmdw.repository;

import com.example.dmdw.model.FactSales;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface FactSalesRepository extends JpaRepository<FactSales, Long> {

    @Query(value = """
            SELECT
                fs.location_id AS locationId,
                dl.location_name AS locationName,
                COUNT(*) AS totalTransactions,
                COALESCE(SUM(fs.quantity), 0) AS totalUnits
            FROM fact_sales fs
            JOIN dim_location dl ON dl.location_id = fs.location_id
            WHERE fs.product_id = :productId
              AND fs.date_id >= :startDateId
              AND fs.date_id <= :endDateId
            GROUP BY fs.location_id, dl.location_name
            ORDER BY dl.location_name
            """, nativeQuery = true)
    List<LocationSalesSummaryView> findSalesByProductAndLocationForPeriodDw(
            @Param("productId") Integer productId,
            @Param("startDateId") Integer startDateId,
            @Param("endDateId") Integer endDateId
    );

    @Query(value = """
            SELECT COALESCE(MAX(daily_units), 0)
            FROM (
                SELECT fs.date_id,
                       SUM(fs.quantity) AS daily_units
                FROM fact_sales fs
                WHERE fs.product_id = :productId
                  AND fs.location_id = :locationId
                  AND fs.date_id >= :startDateId
                  AND fs.date_id <= :endDateId
                GROUP BY fs.date_id
            ) t
            """, nativeQuery = true)
    Integer findMaxDailyUnitsByProductAndLocationForPeriodDw(
            @Param("productId") Integer productId,
            @Param("locationId") Integer locationId,
            @Param("startDateId") Integer startDateId,
            @Param("endDateId") Integer endDateId
    );
}
