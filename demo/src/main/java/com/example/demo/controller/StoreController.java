package com.example.demo.controller;

import com.example.demo.dto.Store;
import com.example.demo.dto.response.StoreResponse;
import com.example.demo.service.StoreService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/store")
public class StoreController {
    @Autowired
    private StoreService storeService;

    @GetMapping()
    public ResponseEntity<List<StoreResponse>> getAllStores() {
        return storeService.getAllStores();
    }

    @GetMapping("/{store-id}")
    public ResponseEntity<?> getStoreByStoreId(@PathVariable("store-id") String storeId) {
        return storeService.getStoreByStoreId(storeId);
    }

    @PostMapping()
    public ResponseEntity<?> addStore(@RequestBody Store store, HttpServletRequest request) {
        return storeService.addStore(store, request);
    }

    @DeleteMapping("/{store-id}")
    public ResponseEntity<?> deleteStore(@PathVariable("store-id") String storeId) {
        return storeService.deleteStore(storeId);
    }

    @PutMapping()
    public ResponseEntity<?> updateStore(@RequestBody Store store, HttpServletRequest request) {
        return storeService.updateStore(store, request);
    }
}
