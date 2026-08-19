package com.synth.ordertracking.service;

import com.synth.ordertracking.dto.OrderResponse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public interface NotificationService {

    void sendOrderStatusUpdate(OrderResponse payload);

    default List<Map<String, Object>> getSentPayloads() {
        return Collections.emptyList();
    }

    class InMemoryNotificationService implements NotificationService {
        private final List<Map<String, Object>> sentPayloads = new ArrayList<>();

        @Override
        public void sendOrderStatusUpdate(OrderResponse payload) {
            // Placeholder for external SMS/push provider.
            // Test-only observable state.
            sentPayloads.add(Map.of(
                    "id", payload.getId(),
                    "orderCode", payload.getOrderCode(),
                    "customerId", payload.getCustomerId(),
                    "customerName", payload.getCustomerName(),
                    "customerPhone", payload.getCustomerPhone(),
                    "deliveryAddress", payload.getDeliveryAddress(),
                    "status", payload.getStatus() != null ? payload.getStatus().name() : null,
                    "currentLat", payload.getCurrentLat(),
                    "currentLng", payload.getCurrentLng(),
                    "updatedAt", payload.getUpdatedAt() != null ? payload.getUpdatedAt().toString() : null
            ));
        }

        @Override
        public List<Map<String, Object>> getSentPayloads() {
            return sentPayloads;
        }
    }
}
