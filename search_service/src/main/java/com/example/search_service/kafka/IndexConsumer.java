package com.example.search_service.kafka;

import com.example.search_service.model.OrderSearchDocument;
import com.example.search_service.repository.OrderSearchRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Map;
import java.util.Set;

@Component
public class IndexConsumer {

    private static final Logger log = LoggerFactory.getLogger(IndexConsumer.class);

    private static final String ORDER_CREATED_TOPIC = "order-created";
    private static final String ORDER_COMPLETED_TOPIC = "order-completed";

    private static final Set<String> COMPENSATION_TOPICS = Set.of(
            "payment-failed",
            "inventory-rollback",
            "shipping-failed",
            "payment-refunded",
            "inventory-restored",
            "shipping-returned"
    );

    private static final Map<String, String> STATUS_BY_TOPIC = Map.ofEntries(
            Map.entry(ORDER_CREATED_TOPIC, "created"),
            Map.entry(ORDER_COMPLETED_TOPIC, "completed"),
            Map.entry("payment-failed", "payment_failed"),
            Map.entry("inventory-rollback", "inventory_rollback"),
            Map.entry("shipping-failed", "shipping_failed"),
            Map.entry("payment-refunded", "payment_refunded"),
            Map.entry("inventory-restored", "inventory_restored"),
            Map.entry("shipping-returned", "shipping_returned")
    );

    private final OrderSearchRepository repository;
    private final IndexProducer indexProducer;

    public IndexConsumer(OrderSearchRepository repository, IndexProducer indexProducer) {
        this.repository = repository;
        this.indexProducer = indexProducer;
    }

    @KafkaListener(
            topics = {
                    ORDER_CREATED_TOPIC,
                    ORDER_COMPLETED_TOPIC,
                    "payment-failed",
                    "inventory-rollback",
                    "shipping-failed",
                    "payment-refunded",
                    "inventory-restored",
                    "shipping-returned"
            },
            groupId = "search-service"
    )
    public void handleOrderLifecycleEvents(OrderEvent event,
                                           @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
        log.info("Received {} for order {}", topic, event.getOrderId());
        String status = STATUS_BY_TOPIC.getOrDefault(topic, topic);
        OrderSearchDocument document = new OrderSearchDocument(
                event.getOrderId(),
                status,
                Instant.now()
        );
        try {
            repository.upsert(document);
        } catch (Exception exception) {
            log.error("Failed to index order {} from topic {}", event.getOrderId(), topic, exception);
            indexProducer.sendIndexingFailed(new IndexFailureEvent(
                    event.getOrderId(),
                    topic,
                    exception.getMessage()
            ));
        }
    }

    public boolean isCompensationTopic(String topic) {
        return COMPENSATION_TOPICS.contains(topic);
    }
}
