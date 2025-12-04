package com.example.demo.service;

import com.example.demo.dto.Product;
import com.example.demo.dto.ProductCategory;
import com.example.demo.dto.Store;
import com.example.demo.dto.response.ProductResponse;
import com.example.demo.repository.ProductCategoryRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.StoreRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductCategoryRepository productCategoryRepository;

    @Autowired
    private StoreRepository storeRepository;

    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(productRepository.findAllProducts());
    }

    public ResponseEntity<?> getProductById(String productId) {
        if(productId.length() != 10 || !productId.matches("^PR\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Product ID");
        }
        Optional<ProductResponse> product = productRepository.findByProductId(productId);
        return product.isPresent() ? ResponseEntity.ok(product.get()) : ResponseEntity.notFound().build();
    }

    public ResponseEntity<?> getProductsByStoreId(String storeId) {
        if(storeId.length() != 10 || !storeId.matches("^ST\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Store ID");
        }
        Optional<List<ProductResponse>> productList = productRepository.findByStoreStoreId(storeId);
        return productList.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> getProductsByCategory(String productCategoryId) {
        if(productCategoryId.length() != 10 || !productCategoryId.matches("^CT\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Product Category ID");
        }
        Optional<List<ProductResponse>> productList = productRepository.findByProductCategoryProductCategoryId(productCategoryId);
        return productList.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    public ResponseEntity<?> addProduct(Product product, HttpServletRequest request) {
        Optional<Store> store = storeRepository.findById(product.getStore().getStoreId());
        if(store.isEmpty() || request.getSession().getAttribute("USER_ID") == null ||
                !store.get().getUser().getId().equals(request.getSession().getAttribute("USER_ID"))) {
            return ResponseEntity.badRequest().body("Invalid User");
        }
        Optional<ProductCategory> productCategory = productCategoryRepository.findById(product.getProductCategory().getProductCategoryId());
        if(productCategory.isEmpty()) {
            return ResponseEntity.badRequest().body("Invalid Product Category");
        }
        if(product.getProductName().length() > 50) {
            return ResponseEntity.badRequest().body("Product Name is too long");
        }
        List<Product> productList = productRepository.findAll();
        if(productList.isEmpty()) {
            product.setProductId(String.format("PR%08d", 1));
        }
        else {
            product.setProductId(
                    String.format("PR%08d",
                            Integer.parseInt(
                                    productList.get(
                                            productList.size()-1)
                                            .getProductId()
                                            .substring(2)
                            ) + 1
                    )
            );
        }
        productRepository.save(product);
        return ResponseEntity.ok("Product Added Successfully");
    }

    public ResponseEntity<?> deleteProduct(String productId) {
        if(productId.length() != 10 || !productId.matches("^PR\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Product ID");
        }
        Optional<Product> product = productRepository.findById(productId);
        if(product.isPresent()) {
            productRepository.delete(product.get());
            return ResponseEntity.ok("Product Deleted Successfully");
        }
        return ResponseEntity.notFound().build();
    }

    public ResponseEntity<?> updateProduct(Product product) {
        if(product.getProductId() == null) {
            return ResponseEntity.badRequest().body("Product ID is Empty");
        }
        if(product.getProductId().length() != 10 || !product.getProductId().matches("^PR\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Product ID");
        }
        if(product.getProductCategory() == null ||
                productCategoryRepository.findById(
                        product.getProductCategory().getProductCategoryId()).isEmpty()
        ) {
            return ResponseEntity.badRequest().body("Invalid Product Category");
        }

        Optional<Product> oldProduct = productRepository.findById(product.getProductId());
        if(oldProduct.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        if(product.getStore() == null ||
                !product.getStore().getStoreId().equals(
                        oldProduct.get().getStore().getStoreId()
                )
        ) {
            return ResponseEntity.badRequest().body("Invalid Store");
        }

        if (product.getProductName() != null) {
            oldProduct.get().setProductName(product.getProductName());
        }
        if(product.getDescription() != null) {
            oldProduct.get().setDescription(product.getDescription());
        }
        if(product.getPrice() != null) {
            oldProduct.get().setPrice(product.getPrice());
        }
        if(product.getStock() != null) {
            oldProduct.get().setStock(product.getStock());
        }
        if(product.getImageUrl() != null) {
            oldProduct.get().setImageUrl(product.getImageUrl());
        }
        if(product.getProductCategory().getProductCategoryId() != null) {
            oldProduct.get().setProductCategory(productCategoryRepository.findById(
                    product.getProductCategory().getProductCategoryId()).get()
            );
        }
        productRepository.save(oldProduct.get());
        return ResponseEntity.ok("Product Updated Successfully");
    }
}
