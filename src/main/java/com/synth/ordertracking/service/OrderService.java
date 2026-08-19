package com.synth.ordertracking.service;

import com.synth.ordertracking.dto.CreateOrderRequest;
import com.synth.ordertracking.dto.UpdateStatusRequest;
import com.synth.ordertracking.entity.Order;
import com.synth.ordertracking.entity.OrderStatusHistory;
import com.synth.ordertracking.enums.OrderStatus;
import com.synth.ordertracking.repository.OrderRepository;
import com.synth.ordertracking.repository.OrderStatusHistoryRepository;
import com.synth.ordertracking.websocket.OrderUpdatePublisher;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;

@Service
public class OrderService {

    private static final String CODE_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    private final OrderRepository orderRepository;
    private final OrderStatusHistoryRepository historyRepository;
    private final OrderUpdatePublisher publisher;
    private final ApplicationEventPublisher eventPublisher;

    public OrderService(OrderRepository orderRepository,
                         OrderStatusHistoryRepository historyRepository,
                         OrderUpdatePublisher publisher,
                         ApplicationEventPublisher eventPublisher) {
        this.orderRepository = orderRepository;
        this.historyRepository = historyRepository;
        this.publisher = publisher;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public Order createOrder(CreateOrderRequest request) {
        Order order = new Order();
        order.setOrderCode(generateOrderCode());
        order.setCustomerId(request.getCustomerId());
        order.setCustomerName(request.getCustomerName());
        order.setCustomerPhone(request.getCustomerPhone());
        order.setDeliveryAddress(request.getDeliveryAddress());
        order.setStatus(OrderStatus.CREATED);

        Order saved = orderRepository.save(order);
        historyRepository.save(new OrderStatusHistory(saved.getId(), OrderStatus.CREATED, "Order created"));

        publisher.publish(saved);
        return saved;
    }

    public Order getByCode(String orderCode) {
        return orderRepository.findByOrderCode(orderCode)
                .orElseThrow(() -> new OrderNotFoundException(orderCode));
    }

    @Transactional
    public Order updateStatus(String orderCode, UpdateStatusRequest request) {
        Order order = getByCode(orderCode);

        order.setStatus(request.getStatus());
        if (request.getLat() != null) {
            order.setCurrentLat(request.getLat());
        }
        if (request.getLng() != null) {
            order.setCurrentLng(request.getLng());
        }

        Order saved = orderRepository.save(order);
        OrderStatusHistory history = historyRepository.save(new OrderStatusHistory(saved.getId(), request.getStatus(), request.getNote()));

        publisher.publish(saved);

        eventPublisher.publishEvent(new OrderStatusChangedEvent(saved.getId(), saved.getOrderCode(), request.getStatus()));
        return saved;
    }

    private String generateOrderCode() {
        StringBuilder suffix = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            suffix.append(CODE_CHARS.charAt(RANDOM.nextInt(CODE_CHARS.length())));
        }
        return "ORD-" + suffix;
    }

    public static class OrderStatusChangedEvent {
        private final Long orderDbId;
        private final String orderCode;
        private final OrderStatus newStatus;

        public OrderStatusChangedEvent(Long orderDbId, String orderCode, OrderStatus newStatus) {
            this.orderDbId = orderDbId;
            this.orderCode = orderCode;
            this.newStatus = newStatus;
        }

        public Long getOrderDbId() {
            return orderDbId;
        }

        public String getOrderCode() {
            return orderCode;
        }

        public OrderStatus getNewStatus() {
            return newStatus;
        }
    }
}
