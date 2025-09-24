package com.example.search_service.repository;

import com.example.search_service.model.OrderSearchDocument;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryOrderSearchRepository implements OrderSearchRepository {

    private static final Logger log = LoggerFactory.getLogger(InMemoryOrderSearchRepository.class);

    private final Map<Long, OrderSearchDocument> store = new ConcurrentHashMap<>();

    @Override
    public void upsert(OrderSearchDocument document) {
        log.debug("Upserting search document for order {}", document.getOrderId());
        store.put(document.getOrderId(), document);
    }

    @Override
    public Optional<OrderSearchDocument> findByOrderId(Long orderId) {
        return Optional.ofNullable(store.get(orderId));
    }

    @Override
    public void deleteByOrderId(Long orderId) {
        log.debug("Deleting search document for order {}", orderId);
        store.remove(orderId);
    }
}
