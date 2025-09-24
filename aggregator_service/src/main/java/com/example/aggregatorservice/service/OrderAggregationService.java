package com.example.aggregatorservice.service;

import com.example.aggregatorservice.client.CustomerServiceClient;
import com.example.aggregatorservice.client.OrderServiceClient;
import com.example.aggregatorservice.dto.AggregatedOrderView;
import com.example.aggregatorservice.dto.CustomerEnvelope;
import com.example.aggregatorservice.dto.OrderDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderAggregationService {

    private final OrderServiceClient orderServiceClient;
    private final CustomerServiceClient customerServiceClient;

    public OrderAggregationService(OrderServiceClient orderServiceClient,
                                   CustomerServiceClient customerServiceClient) {
        this.orderServiceClient = orderServiceClient;
        this.customerServiceClient = customerServiceClient;
    }

    public List<AggregatedOrderView> fetchAllOrdersWithCustomer() {
        List<OrderDto> orders = orderServiceClient.getOrders();
        if (orders == null || orders.isEmpty()) {
            return Collections.emptyList();
        }
        return orders.stream()
                .map(this::buildAggregatedView)
                .collect(Collectors.toList());
    }

    public Optional<AggregatedOrderView> fetchOrderWithCustomer(Long orderId) {
        if (orderId == null) {
            return Optional.empty();
        }
        return fetchAllOrdersWithCustomer().stream()
                .filter(order -> orderId.equals(order.getOrderId()))
                .findFirst();
    }

    private AggregatedOrderView buildAggregatedView(OrderDto order) {
        AggregatedOrderView view = new AggregatedOrderView();
        view.setOrderId(order.getId());
        view.setOrderStatus(order.getOrderStatus());
        view.setPaymentStatus(order.getPaymentStatus());
        view.setAddress(order.getAddress());
        view.setCreationDate(order.getCreationDate());
        view.setEstimatedDeliveryTime(order.getEstimatedDeliveryTime());
        view.setCustomerPhoneNumber(order.getCustomerPhoneNumber());
        if (order.getProducts() != null) {
            view.setProducts(new ArrayList<>(order.getProducts()));
        } else {
            view.setProducts(Collections.emptyList());
        }

        if (order.getCustomerId() != null) {
            CustomerEnvelope envelope = customerServiceClient.getCustomerById(order.getCustomerId());
            if (envelope != null) {
                envelope.unwrap().ifPresent(view::setCustomer);
            }
        }

        return view;
    }
}
