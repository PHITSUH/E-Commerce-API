package com.example.demo.repository;

import com.example.demo.dto.Product;
import com.example.demo.dto.response.ProductResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    @Query("""
    SELECT NEW com.example.demo.dto.response.ProductResponse(
        p.productId,
        p.productName,
        p.description,
        p.price,
        p.stock,
        p.imageUrl,
        s.storeName,
        pc.productCategoryName
        )
    FROM Product p
    JOIN Store s ON p.store = s
    JOIN ProductCategory pc ON p.productCategory = pc
    """)
    List<ProductResponse> findAllProducts();

    @Query("""
    SELECT NEW com.example.demo.dto.response.ProductResponse(
        p.productId,
        p.productName,
        p.description,
        p.price,
        p.stock,
        p.imageUrl,
        s.storeName,
        pc.productCategoryName
        )
    FROM Product p
    JOIN Store s ON p.store = s
    JOIN ProductCategory pc ON p.productCategory = pc
    WHERE p.store.storeId = :storeId
    """)
    Optional<List<ProductResponse>> findByStoreStoreId(String storeId);

    @Query("""
    SELECT NEW com.example.demo.dto.response.ProductResponse(
        p.productId,
        p.productName,
        p.description,
        p.price,
        p.stock,
        p.imageUrl,
        s.storeName,
        pc.productCategoryName
        )
    FROM Product p
    JOIN Store s ON p.store = s
    JOIN ProductCategory pc ON p.productCategory = pc
    WHERE p.productCategory.productCategoryId = :productCategoryId
    """)
    Optional<List<ProductResponse>> findByProductCategoryProductCategoryId(String productCategoryId);

    @Query("""
    SELECT NEW com.example.demo.dto.response.ProductResponse(
        p.productId,
        p.productName,
        p.description,
        p.price,
        p.stock,
        p.imageUrl,
        s.storeName,
        pc.productCategoryName
        )
    FROM Product p
    JOIN Store s ON p.store = s
    JOIN ProductCategory pc ON p.productCategory = pc
    WHERE p.productId = :productId
    """)
    Optional<ProductResponse> findByProductId(String id);
}
