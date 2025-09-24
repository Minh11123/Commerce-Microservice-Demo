package com.example.search_service.kafka;

public class IndexFailureEvent {

    private Long orderId;
    private String topic;
    private String reason;

    public IndexFailureEvent() {
    }

    public IndexFailureEvent(Long orderId, String topic, String reason) {
        this.orderId = orderId;
        this.topic = topic;
        this.reason = reason;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
