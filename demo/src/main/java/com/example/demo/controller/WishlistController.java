package com.example.demo.controller;

import com.example.demo.dto.Wishlist;
import com.example.demo.dto.response.WishlistResponse;
import com.example.demo.service.WishlistService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {
    @Autowired
    private WishlistService wishlistService;

    @GetMapping()
    public ResponseEntity<List<WishlistResponse>> getAllWishlists() {
        return wishlistService.getAll();
    }

    @GetMapping("/user/{user-id}")
    public ResponseEntity<?> getAllWishlistsByUser(@PathVariable("user-id") long userId, HttpServletRequest request) {
        return wishlistService.getWishlistsByUser(userId, request);
    }

    @PostMapping()
    public ResponseEntity<?> addWishlist(@RequestBody Wishlist wishlist, HttpServletRequest request) {
        return wishlistService.addWishlist(wishlist, request);
    }

    @DeleteMapping("/{wishlist-id}")
    public ResponseEntity<?> deleteWishlist(@PathVariable("wishlist-id") String wishlistId) {
        return wishlistService.deleteWishlist(wishlistId);
    }
}
