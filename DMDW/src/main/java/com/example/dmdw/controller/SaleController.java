package com.example.dmdw.controller;

import com.example.dmdw.dto.SaleRequest;
import com.example.dmdw.model.Customer;
import com.example.dmdw.model.Location;
import com.example.dmdw.model.Product;
import com.example.dmdw.model.Sale;
import com.example.dmdw.repository.CustomerRepository;
import com.example.dmdw.repository.LocationRepository;
import com.example.dmdw.repository.ProductRepository;
import com.example.dmdw.repository.SaleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleRepository saleRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final LocationRepository locationRepository;

    public SaleController(SaleRepository saleRepository,
                          CustomerRepository customerRepository,
                          ProductRepository productRepository,
                          LocationRepository locationRepository) {
        this.saleRepository = saleRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.locationRepository = locationRepository;
    }

    @PostMapping
    public ResponseEntity<Sale> createSale(@RequestBody SaleRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
        Location location = locationRepository.findById(request.getLocationId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Location not found"));

        Sale sale = new Sale();
        sale.setCustomer(customer);
        sale.setProduct(product);
        sale.setLocation(location);
        sale.setQuantity(request.getQuantity());
        sale.setUnitPriceAtSale(request.getUnitPriceAtSale() != null ? request.getUnitPriceAtSale() : product.getUnitPrice());
        sale.setDiscountAmount(request.getDiscountAmount() != null ? request.getDiscountAmount() : BigDecimal.ZERO);
        sale.setTaxAmount(request.getTaxAmount() != null ? request.getTaxAmount() : BigDecimal.ZERO);
        sale.setSaleDatetime(request.getSaleDatetime() != null ? request.getSaleDatetime() : LocalDateTime.now());

        Sale savedSale = saleRepository.save(sale);
        return new ResponseEntity<>(savedSale, HttpStatus.CREATED);
    }
}
