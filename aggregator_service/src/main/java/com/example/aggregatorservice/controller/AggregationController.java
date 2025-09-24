package com.example.aggregatorservice.controller;

import com.example.aggregatorservice.dto.AggregatedOrderView;
import com.example.aggregatorservice.service.OrderAggregationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/aggregation")
public class AggregationController {

    private final OrderAggregationService orderAggregationService;

    public AggregationController(OrderAggregationService orderAggregationService) {
        this.orderAggregationService = orderAggregationService;
    }

    @GetMapping("/orders")
    public ResponseEntity<List<AggregatedOrderView>> getAggregatedOrders() {
        return ResponseEntity.ok(orderAggregationService.fetchAllOrdersWithCustomer());
    }

    @GetMapping("/orders/{orderId}")
    public ResponseEntity<AggregatedOrderView> getAggregatedOrder(@PathVariable("orderId") Long orderId) {
        return orderAggregationService.fetchOrderWithCustomer(orderId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
