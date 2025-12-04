package com.example.demo.controller;

import com.example.demo.dto.Product;
import com.example.demo.dto.response.ProductResponse;
import com.example.demo.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping()
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/store/{store-id}")
    public ResponseEntity<?> getProductsByStoreId(@PathVariable(name = "store-id") String storeId) {
        return productService.getProductsByStoreId(storeId);
    }

    @GetMapping("/product-category/{product-category-id}")
    public ResponseEntity<?> getProductsByCategoryId(@PathVariable(name = "product-category-id") String productCategoryId) {
        return productService.getProductsByCategory(productCategoryId);
    }

    @GetMapping("/{product-id}")
    public ResponseEntity<?> getProductById(@PathVariable(name = "product-id") String productId) {
        return productService.getProductById(productId);
    }

    @PostMapping()
    public ResponseEntity<?> addProduct(@RequestBody Product product, HttpServletRequest request) {
        return productService.addProduct(product, request);
    }

    @DeleteMapping("{product-id}")
    public ResponseEntity<?> deleteProduct(@PathVariable(name = "product-id") String productId) {
        return productService.deleteProduct(productId);
    }

    @PutMapping()
    public ResponseEntity<?> updateProduct(@RequestBody Product product) {
        return productService.updateProduct(product);
    }
}
