package com.example.demo.dto.response;

public record WishlistResponse(
        String wishlistId,
        String username,
        String productName
) {}
