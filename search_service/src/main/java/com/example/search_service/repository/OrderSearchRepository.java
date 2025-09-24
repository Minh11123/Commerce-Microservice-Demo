package com.example.search_service.repository;

import com.example.search_service.model.OrderSearchDocument;

import java.util.Optional;

public interface OrderSearchRepository {

    void upsert(OrderSearchDocument document);

    Optional<OrderSearchDocument> findByOrderId(Long orderId);

    void deleteByOrderId(Long orderId);
}
