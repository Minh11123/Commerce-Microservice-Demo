package com.example.aggregatorservice.client;

import com.example.aggregatorservice.dto.OrderDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "order-service", path = "/order")
public interface OrderServiceClient {

    @GetMapping
    List<OrderDto> getOrders();
}
