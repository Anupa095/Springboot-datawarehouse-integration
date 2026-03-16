package com.example.dmdw.controller;

import com.example.dmdw.model.DimDate;
import com.example.dmdw.repository.DimDateRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dw/dates")
public class DimDateController {

    private final DimDateRepository dimDateRepository;

    public DimDateController(DimDateRepository dimDateRepository) {
        this.dimDateRepository = dimDateRepository;
    }

    @PostMapping
    public ResponseEntity<DimDate> createDimDate(@RequestBody DimDate dimDate) {
        DimDate savedDate = dimDateRepository.save(dimDate);
        return new ResponseEntity<>(savedDate, HttpStatus.CREATED);
    }
}
