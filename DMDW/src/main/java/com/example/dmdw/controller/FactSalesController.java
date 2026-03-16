package com.example.dmdw.controller;

import com.example.dmdw.model.FactSales;
import com.example.dmdw.repository.FactSalesRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dw/sales")
public class FactSalesController {

    private final FactSalesRepository factSalesRepository;

    public FactSalesController(FactSalesRepository factSalesRepository) {
        this.factSalesRepository = factSalesRepository;
    }

    @PostMapping
    public ResponseEntity<FactSales> createFactSales(@RequestBody FactSales factSales) {
        FactSales savedSales = factSalesRepository.save(factSales);
        return new ResponseEntity<>(savedSales, HttpStatus.CREATED);
    }
}
