package com.example.demo.repository;

import com.example.demo.dto.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, String> {
    Optional<ProductCategory> findByProductCategoryId(String id);
    boolean existsByProductCategoryName(String productCategoryName);
}
