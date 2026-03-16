package com.example.dmdw.repository;

import com.example.dmdw.model.DimProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DimProductRepository extends JpaRepository<DimProduct, Integer> {
}
