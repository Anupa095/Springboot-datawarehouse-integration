package com.example.dmdw.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SaleRequest {
    private Long customerId;
    private Long productId;
    private Long locationId;
    private Integer quantity;
    private BigDecimal unitPriceAtSale;
    private BigDecimal discountAmount;
    private BigDecimal taxAmount;
    private LocalDateTime saleDatetime;

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPriceAtSale() {
        return unitPriceAtSale;
    }

    public void setUnitPriceAtSale(BigDecimal unitPriceAtSale) {
        this.unitPriceAtSale = unitPriceAtSale;
    }

    public BigDecimal getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(BigDecimal discountAmount) {
        this.discountAmount = discountAmount;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public LocalDateTime getSaleDatetime() {
        return saleDatetime;
    }

    public void setSaleDatetime(LocalDateTime saleDatetime) {
        this.saleDatetime = saleDatetime;
    }
}
