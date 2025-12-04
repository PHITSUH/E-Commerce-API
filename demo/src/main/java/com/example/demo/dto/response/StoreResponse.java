package com.example.demo.dto.response;

import lombok.*;
import lombok.extern.slf4j.Slf4j;


public record StoreResponse(
         String storeId,
         String storeName,
         String description,
         String username) {}
