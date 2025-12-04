package com.example.demo.service;

import com.example.demo.dto.Product;
import com.example.demo.dto.User;
import com.example.demo.dto.Wishlist;
import com.example.demo.dto.response.WishlistResponse;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WishlistRepository;
import com.example.demo.utility.UserUtility;
import com.example.demo.validator.UserValidator;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class WishlistService {
    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    public ResponseEntity<List<WishlistResponse>> getAll() {
        return ResponseEntity.ok(wishlistRepository.findAllWishlists());
    }

    public ResponseEntity<?> getWishlistsByUser(Long userId, HttpServletRequest request) {
        Optional<User> user = userRepository.findById(userId);
        if(user.isEmpty() || (!UserUtility.getUserId(request).equals(userId) &&
                !user.get().getRole().equals("Admin")) ) {
            return ResponseEntity.badRequest().body("User is Invalid");
        }
        Optional<List<WishlistResponse>> wishlistResponses = wishlistRepository.findWishlistsByUserId(userId);
        return wishlistResponses.isPresent() ?
                ResponseEntity.ok(wishlistResponses.get()) : ResponseEntity.notFound().build() ;
    }

    public ResponseEntity<?> addWishlist(Wishlist wishlist, HttpServletRequest request) {
        if(wishlist.getUser() == null || request.getSession().getAttribute("USER_ID") == null ||
                !request.getSession().getAttribute("USER_ID").equals(wishlist.getUser().getId())) {
            return ResponseEntity.badRequest().body("User is Invalid");
        }
        Optional<Product> product = productRepository.findById(wishlist.getProduct().getProductId());
        if(product.isEmpty()) {
            return ResponseEntity.badRequest().body("Product Not Found");
        }
        List<Wishlist> wishlistList = wishlistRepository.findAll();
        if(wishlistList.isEmpty()) {
            wishlist.setWishlistId(String.format("WL%08d", 1));
        }
        else {
            wishlist.setWishlistId(
                    String.format("WL%08d",
                            Integer.parseInt(
                                    wishlistList.get(wishlistList.size()-1)
                                            .getWishlistId()
                                            .substring(2)
                            ) + 1
                    )
            );
        }
        wishlistRepository.save(wishlist);
        return ResponseEntity.ok("Wishlist Added");
    }

    public ResponseEntity<?> deleteWishlist(String wishlistId) {
        if(wishlistId.length() != 10 || !wishlistId.matches("^WL\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Wishlist ID");
        }
        Optional<Wishlist> wishlist = wishlistRepository.findById(wishlistId);
        if(wishlist.isEmpty()) {
            return ResponseEntity.badRequest().body("Wishlist Not Found");
        }
        wishlistRepository.delete(wishlist.get());
        return ResponseEntity.ok("Wishlist Deleted");
    }
}
