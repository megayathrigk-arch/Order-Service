package com.example.demo.service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dto.OrderResponse;

@Service
public class OrderService {

    private final RestTemplate restTemplate;

    // Constructor
    public OrderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public OrderResponse getOrder(Long orderId) {

        Map user = restTemplate.getForObject(
                "http://localhost:8087/users/1",
                Map.class
        );

        return new OrderResponse(
                orderId,
                user.get("name").toString()
        );
    }
}