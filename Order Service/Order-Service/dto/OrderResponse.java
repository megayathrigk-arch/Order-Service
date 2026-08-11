package com.example.demo.dto;

public class OrderResponse {

    private Long orderId;
    private String userName;

    public OrderResponse() {
    }

    public OrderResponse(Long orderId, String userName) {
        this.orderId = orderId;
        this.userName = userName;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}