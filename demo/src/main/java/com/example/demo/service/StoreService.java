package com.example.demo.service;

import com.example.demo.dto.Store;
import com.example.demo.dto.response.ProductResponse;
import com.example.demo.dto.response.StoreResponse;
import com.example.demo.repository.StoreRepository;
import com.example.demo.utility.UserUtility;
import com.example.demo.validator.UserValidator;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class StoreService {
    @Autowired
    private StoreRepository storeRepository;

    public ResponseEntity<List<StoreResponse>> getAllStores() {
        return ResponseEntity.ok(storeRepository.findAllStores());
    }

    public ResponseEntity<?> getStoreByStoreId(String storeId) {
        if(storeId.length() != 10 || !storeId.matches("^ST\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Store ID");
        }
        Optional<StoreResponse> store = storeRepository.findStoreByStoreId(storeId);
        return store.isPresent() ? ResponseEntity.ok(store.get()) : ResponseEntity.notFound().build();
    }

    public ResponseEntity<?> addStore(Store store, HttpServletRequest request) {
        if(store.getUser() == null || UserValidator.isUserIdNull(request) ||
                !UserUtility.getUserId(request).equals(store.getUser().getId())) {
            return ResponseEntity.badRequest().body("User is Invalid");
        }
        if(storeRepository.findByStoreName(store.getStoreName()).isPresent()) {
            return ResponseEntity.badRequest().body("Store Name Already Exists");
        }
        List<Store> storeList = storeRepository.findAll();
        if(storeList.isEmpty()) {
            store.setStoreId(String.format("ST%08d", 1));
        }
        else {
            store.setStoreId(
                    String.format("ST%08d",
                            Integer.parseInt(
                                    storeList.get(storeList.size()-1)
                                    .getStoreId()
                                    .substring(2)
                            ) + 1
                    )
            );
        }
        storeRepository.save(store);

        return ResponseEntity.ok().body("Store Added");
    }

    public ResponseEntity<?> deleteStore(String storeId) {
        if(storeId.length() != 10 || !storeId.matches("^ST\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Store ID");
        }
        Optional<StoreResponse> store = storeRepository.findStoreByStoreId(storeId);
        if(store.isPresent()) {
            storeRepository.deleteById(storeId);
            return ResponseEntity.ok().body("Store Deleted");
        }
        return ResponseEntity.badRequest().body("Store Not Found");
    }

    public ResponseEntity<?> updateStore(Store store, HttpServletRequest request) {
        if(store.getUser() == null ||
                !request.getSession().getAttribute("USER_ID").equals(store.getUser().getId())) {
            return ResponseEntity.badRequest().body("User is Invalid");
        }
        if(store.getStoreId() == null || !store.getStoreId().matches("^ST\\d{8}$")) {
            return ResponseEntity.badRequest().body("Invalid Store ID");
        }
        Optional<Store> oldStore = storeRepository.findById(store.getStoreId());
        if(oldStore.isEmpty()) {
            return ResponseEntity.badRequest().body("Store Not Found");
        }
        if(store.getStoreName() != null) {
            oldStore.get().setStoreName(store.getStoreName());
        }
        if(store.getDescription() != null) {
            oldStore.get().setDescription(store.getDescription());
        }
        storeRepository.save(oldStore.get());
        return ResponseEntity.ok().body("Store Updated");
    }
}
