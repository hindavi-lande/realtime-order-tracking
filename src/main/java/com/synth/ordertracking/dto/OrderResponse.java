package com.synth.ordertracking.dto;

import com.synth.ordertracking.entity.Order;
import com.synth.ordertracking.enums.OrderStatus;

import java.time.LocalDateTime;

public class OrderResponse {

    private Long id;
    private String orderCode;
    private String customerId;
    private String customerName;
    private String customerPhone;
    private String deliveryAddress;
    private OrderStatus status;
    private Double currentLat;
    private Double currentLng;
    private LocalDateTime updatedAt;

    public static OrderResponse from(Order order) {
        OrderResponse response = new OrderResponse();
        response.id = order.getId();
        response.orderCode = order.getOrderCode();
        response.customerId = order.getCustomerId();
        response.customerName = order.getCustomerName();
        response.customerPhone = order.getCustomerPhone();
        response.deliveryAddress = order.getDeliveryAddress();
        response.status = order.getStatus();
        response.currentLat = order.getCurrentLat();
        response.currentLng = order.getCurrentLng();
        response.updatedAt = order.getUpdatedAt();
        return response;
    }

    public Long getId() {
        return id;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public Double getCurrentLat() {
        return currentLat;
    }

    public Double getCurrentLng() {
        return currentLng;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
