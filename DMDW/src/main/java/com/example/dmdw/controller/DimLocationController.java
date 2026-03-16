package com.example.dmdw.controller;

import com.example.dmdw.model.DimLocation;
import com.example.dmdw.repository.DimLocationRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dw/locations")
public class DimLocationController {

    private final DimLocationRepository dimLocationRepository;

    public DimLocationController(DimLocationRepository dimLocationRepository) {
        this.dimLocationRepository = dimLocationRepository;
    }

    @PostMapping
    public ResponseEntity<DimLocation> createDimLocation(@RequestBody DimLocation dimLocation) {
        DimLocation savedLocation = dimLocationRepository.save(dimLocation);
        return new ResponseEntity<>(savedLocation, HttpStatus.CREATED);
    }
}
