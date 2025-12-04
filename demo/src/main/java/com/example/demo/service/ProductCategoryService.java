package com.example.demo.service;

import com.example.demo.dto.ProductCategory;
import com.example.demo.repository.ProductCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class ProductCategoryService {
    @Autowired
    private ProductCategoryRepository productCategoryRepository;

    public ResponseEntity<?> getAllProductCategory() {
        return ResponseEntity.ok(productCategoryRepository.findAll());
    }

    public ResponseEntity<?> getProductCategoryById(String categoryId) {
        if(categoryId.length() != 10 || !categoryId.matches("^CT\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Category Id");
        }
        Optional<ProductCategory> category = productCategoryRepository.findByProductCategoryId(categoryId);
        if(category.isPresent()) {
            return ResponseEntity.ok(category.get());
        }
        return ResponseEntity.notFound().build();
    }

    public ResponseEntity<?> addProductCategory(ProductCategory productCategory) {
        if(productCategoryRepository.existsByProductCategoryName(productCategory.getProductCategoryName())) {
            return ResponseEntity.badRequest().body("Product Category already exists");
        }
        if(productCategory.getProductCategoryName().length() > 50) {
            return ResponseEntity.badRequest().body("Product Category Name is too long");
        }
        List<ProductCategory> categoryList = productCategoryRepository.findAll();

        if(categoryList.isEmpty()) {
            productCategory.setProductCategoryId(String.format("CT%08d", 1));
        }
        else {
            productCategory.setProductCategoryId(
                    String.format("CT%08d",
                            Integer.parseInt(
                                    categoryList.get(categoryList.size()-1)
                                            .getProductCategoryId()
                                            .substring(2)
                            ) + 1
                    )
            );
        }
        try {
            productCategoryRepository.save(productCategory);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Something went wrong");
        }
        return ResponseEntity.ok("Product Category Added");
    }

    public ResponseEntity<?> deleteProductCategory(String categoryId) {
        if(categoryId.length() != 10 || !categoryId.matches("^CT\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Category Id");
        }
        Optional<ProductCategory> category = productCategoryRepository.findByProductCategoryId(categoryId);
        if(category.isPresent()) {
            productCategoryRepository.delete(category.get());
            return ResponseEntity.ok("Product Category Deleted");
        }
        return ResponseEntity.notFound().build();
    }

    public ResponseEntity<?> updateProductCategory(ProductCategory productCategory) {
        if(productCategory.getProductCategoryId().length() != 10 ||
                !productCategory.getProductCategoryId().matches("^CT\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Category Id");
        }
        if(productCategory.getProductCategoryName().length() > 50) {
            return ResponseEntity.badRequest().body("Product Category Name is too long");
        }
        Optional<ProductCategory> category = productCategoryRepository.findByProductCategoryId(productCategory.getProductCategoryId());
        if(category.isPresent()) {
            if(productCategory.getProductCategoryName() != null) {
                category.get().setProductCategoryName(productCategory.getProductCategoryName());
            }
            productCategoryRepository.save(category.get());
            return ResponseEntity.ok("Product category Updated");
        }
        return ResponseEntity.notFound().build();
    }
}
