package com.synth.ordertracking.service;

import com.synth.ordertracking.dto.OrderResponse;
import com.synth.ordertracking.entity.Order;
import com.synth.ordertracking.repository.OrderRepository;
import com.synth.ordertracking.service.OrderService.OrderStatusChangedEvent;
import org.springframework.context.event.TransactionalEventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;

@Component
public class OrderStatusNotificationListener {

    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public OrderStatusNotificationListener(OrderRepository orderRepository,
                                           NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onOrderStatusChanged(OrderStatusChangedEvent event) {
        Order order = orderRepository.findById(event.getOrderDbId())
                .orElseThrow(() -> new IllegalStateException("Order not found for notification: " + event.getOrderDbId()));

        // Build notification payload by reusing OrderResponse.
        OrderResponse payload = OrderResponse.from(order);
        notificationService.sendOrderStatusUpdate(payload);
    }
}
