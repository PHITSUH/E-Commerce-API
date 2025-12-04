package com.example.demo.repository;

import com.example.demo.dto.Wishlist;
import com.example.demo.dto.response.WishlistResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, String> {
    @Query("""
    SELECT NEW com.example.demo.dto.response.WishlistResponse(
        w.wishlistId,
        u.username,
        p.productName
        )
        FROM Wishlist w
        JOIN User u ON w.user = u
        JOIN Product p ON w.product = p
    """)
    List<WishlistResponse> findAllWishlists();

    @Query("""
    SELECT NEW com.example.demo.dto.response.WishlistResponse(
        w.wishlistId,
        u.username,
        p.productName
        )
        FROM Wishlist w
        JOIN User u ON w.user = u
        JOIN Product  p ON w.product = p
        WHERE w.user.id = :userId
    """)
    Optional<List<WishlistResponse>> findWishlistsByUserId(Long userId);
}
