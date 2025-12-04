package com.example.demo.controller;

import com.example.demo.dto.ProductCategory;
import com.example.demo.service.ProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/category")
public class ProductCategoryController {
    @Autowired
    private ProductCategoryService productCategoryService;

    @GetMapping()
    public ResponseEntity<?> getAllCategory() {
        return productCategoryService.getAllProductCategory();
    }

    @GetMapping("/{product-category-id}")
    public ResponseEntity<?> getCategoryById(@PathVariable("product-category-id") String categoryId) {
        return productCategoryService.getProductCategoryById(categoryId);
    }

    @PostMapping()
    public ResponseEntity<?> addCategory(@RequestBody ProductCategory productCategory) {
        return productCategoryService.addProductCategory(productCategory);
    }

    @DeleteMapping("/{product-category-id}")
    public ResponseEntity<?> deleteCategory(@PathVariable("product-category-id") String categoryId) {
        return productCategoryService.deleteProductCategory(categoryId);
    }

    @PutMapping()
    public ResponseEntity<?> updateCategory(@RequestBody ProductCategory productCategory) {
        return productCategoryService.updateProductCategory(productCategory);
    }
}
