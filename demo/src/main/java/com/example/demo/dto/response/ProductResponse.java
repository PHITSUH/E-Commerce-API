package com.example.demo.dto.response;

public record ProductResponse(
        String productId,
        String productName,
        String description,
        float price,
        int stock,
        String imageUrl,
        String storeName,
        String productCategoryName
) {}
