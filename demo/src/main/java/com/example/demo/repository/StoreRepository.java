package com.example.demo.repository;

import com.example.demo.dto.Store;
import com.example.demo.dto.response.StoreResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StoreRepository extends JpaRepository<Store, String> {

    @Query("""
    SELECT NEW com.example.demo.dto.response.StoreResponse(
        s.storeId,
        s.storeName,
        s.description,
        u.username
        )
        FROM Store s
        JOIN User u ON s.user = u
        ORDER BY s.storeId
    """)
    List<StoreResponse> findAllStores();

    @Query("""
    SELECT NEW com.example.demo.dto.response.StoreResponse(
        s.storeId,
        s.storeName,
        s.description,
        u.username
        )
        FROM Store s
        JOIN User u ON s.user = u
        WHERE s.storeId = :storeId
    """)
    Optional<StoreResponse> findStoreByStoreId(String storeId);

    Optional<Store> findByStoreName(String storeName);
}
