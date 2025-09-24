package com.example.aggregatorservice.client;

import com.example.aggregatorservice.dto.CustomerEnvelope;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service", path = "/customer")
public interface CustomerServiceClient {

    @GetMapping("/{id}")
    CustomerEnvelope getCustomerById(@PathVariable("id") Long id);
}
