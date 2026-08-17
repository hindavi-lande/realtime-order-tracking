package com.synth.ordertracking;

import com.synth.ordertracking.dto.CreateOrderRequest;
import com.synth.ordertracking.dto.UpdateStatusRequest;
import com.synth.ordertracking.entity.Order;
import com.synth.ordertracking.enums.OrderStatus;
import com.synth.ordertracking.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class OrderServiceIntegrationTest {

    @Autowired
    private OrderService orderService;

    @Test
    void createsOrderAndUpdatesStatus() {
        CreateOrderRequest createRequest = new CreateOrderRequest();
        createRequest.setCustomerName("Test Customer");
        createRequest.setCustomerPhone("+91-9000000000");
        createRequest.setDeliveryAddress("42 Test Lane");

        Order created = orderService.createOrder(createRequest);
        assertThat(created.getId()).isNotNull();
        assertThat(created.getStatus()).isEqualTo(OrderStatus.CREATED);

        UpdateStatusRequest updateRequest = new UpdateStatusRequest();
        updateRequest.setStatus(OrderStatus.OUT_FOR_DELIVERY);
        updateRequest.setNote("Picked up by rider");
        updateRequest.setLat(18.52);
        updateRequest.setLng(73.85);

        Order updated = orderService.updateStatus(created.getOrderCode(), updateRequest);
        assertThat(updated.getStatus()).isEqualTo(OrderStatus.OUT_FOR_DELIVERY);
        assertThat(updated.getCurrentLat()).isEqualTo(18.52);
    }
}
