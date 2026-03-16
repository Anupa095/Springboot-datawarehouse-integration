package com.example.dmdw.controller;

import com.example.dmdw.model.DimProduct;
import com.example.dmdw.repository.DimProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dw/products")
public class DimProductController {

    private final DimProductRepository dimProductRepository;

    public DimProductController(DimProductRepository dimProductRepository) {
        this.dimProductRepository = dimProductRepository;
    }

    @PostMapping
    public ResponseEntity<DimProduct> createDimProduct(@RequestBody DimProduct dimProduct) {
        DimProduct savedProduct = dimProductRepository.save(dimProduct);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }
}
