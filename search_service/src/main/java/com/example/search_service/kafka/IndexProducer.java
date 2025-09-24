package com.example.search_service.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class IndexProducer {

    public static final String INDEX_FAILURE_TOPIC = "order-indexing-failed";

    private static final Logger log = LoggerFactory.getLogger(IndexProducer.class);

    private final KafkaTemplate<String, IndexFailureEvent> kafkaTemplate;

    public IndexProducer(KafkaTemplate<String, IndexFailureEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendIndexingFailed(IndexFailureEvent event) {
        log.warn("Emitting indexing failure for order {} from topic {}", event.getOrderId(), event.getTopic());
        kafkaTemplate.send(INDEX_FAILURE_TOPIC, event);
    }
}
