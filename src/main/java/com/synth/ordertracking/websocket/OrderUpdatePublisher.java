package com.synth.ordertracking.websocket;

import com.synth.ordertracking.dto.OrderResponse;
import com.synth.ordertracking.entity.Order;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderUpdatePublisher {

    private final SimpMessagingTemplate messagingTemplate;

    public OrderUpdatePublisher(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    public void publish(Order order) {
        messagingTemplate.convertAndSend(
                "/topic/orders/" + order.getOrderCode(),
                OrderResponse.from(order)
        );
    }
}
